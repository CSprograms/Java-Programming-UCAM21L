package safe; public class Access { public static int run(int x){return Hidden.twice(x);} } class Hidden {static int twice(int x){return 2*x;}}
