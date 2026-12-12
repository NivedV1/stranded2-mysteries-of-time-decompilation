/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class y {
    public b[] a;
    public int a;

    public y(byte by) {
        this.a = new b[15];
    }

    public y() {
        this.a = new b[50];
    }

    public final int a() {
        return this.a;
    }

    public final b a(int n2) {
        return this.a[n2];
    }

    public final void a(b b2) {
        if (this.a + 1 > this.a.length) {
            b[] bArray = new b[this.a.length + 10];
            System.arraycopy((Object)this.a, (int)0, (Object)bArray, (int)0, (int)this.a);
            this.a = null;
            this.a = bArray;
        }
        this.a[this.a++] = b2;
    }

    public final void b(b b2) {
        if (this.a == 1) {
            this.a = 0;
            return;
        }
        int n2 = -1;
        int n3 = this.a;
        while (n3-- != 0) {
            if (this.a[n3] != b2) continue;
            n2 = n3;
            break;
        }
        if (n2 != -1) {
            System.arraycopy((Object)this.a, (int)(n2 + 1), (Object)this.a, (int)n2, (int)(this.a - (n2 + 1)));
            --this.a;
        }
    }

    public final void a() {
        this.a = 0;
    }

    public final boolean a(b b2) {
        int n2 = this.a;
        while (n2-- != 0) {
            if (this.a[n2] != b2) continue;
            return true;
        }
        return false;
    }
}

