import subprocess, tempfile, json, shutil
from pathlib import Path

def run(root, cases):
    count = 0
    for key, arguments, expected, changes in cases:
        folder = root / "Workouts" / key
        name = "Workout" + key
        with tempfile.TemporaryDirectory() as temp:
            work = Path(temp) / key
            shutil.copytree(folder, work, ignore=shutil.ignore_patterns("*.class"))
            source = work / (name + ".java")
            if changes:
                code = source.read_text(encoding="utf8")
                for old, new in changes:
                    if code.count(old) != 1:
                        raise ValueError(f"{key} needs the original source for Test 2")
                    code = code.replace(old, new)
                source.write_text(code, encoding="utf8")
            sources = sorted(str(p.relative_to(work)) for p in work.rglob("*.java"))
            subprocess.run(["javac", "-encoding", "UTF-8", "-d", ".", *sources],
                           cwd=work, check=True, timeout=30)
            result = subprocess.run(["java", "-cp", ".", name, *arguments],
                                    cwd=work, capture_output=True, text=True, timeout=15)
            if result.returncode or result.stdout != expected + "\n":
                raise AssertionError((key, arguments, expected, result.stdout, result.stderr))
            count += 1
    print(f"{count} workout test cases passed.")

if __name__ == "__main__":
    root = Path(__file__).resolve().parent
    cases = json.loads((root / "workout-tests.json").read_text(encoding="utf8"))
    run(root, cases)
