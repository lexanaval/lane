package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d05 extends f05 implements Iterator, s64 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5322m;

    public d05(g05 g05Var, byte b) {
        this.f5322m = b;
        g05Var.getClass();
        this.f8666l = g05Var;
        this.f8664j = -1;
        this.f8665k = g05Var.f10311p;
        m3229d();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5322m) {
            case 0:
                m3228c();
                int i = this.f8663i;
                g05 g05Var = (g05) this.f8666l;
                if (i >= g05Var.f10309n) {
                    bf2.m1136e();
                    return null;
                }
                this.f8663i = i + 1;
                this.f8664j = i;
                e05 e05Var = new e05(g05Var, i);
                m3229d();
                return e05Var;
            case 1:
                m3228c();
                int i2 = this.f8663i;
                g05 g05Var2 = (g05) this.f8666l;
                if (i2 >= g05Var2.f10309n) {
                    bf2.m1136e();
                    return null;
                }
                this.f8663i = i2 + 1;
                this.f8664j = i2;
                Object obj = g05Var2.f10304i[i2];
                m3229d();
                return obj;
            default:
                m3228c();
                int i3 = this.f8663i;
                g05 g05Var3 = (g05) this.f8666l;
                if (i3 >= g05Var3.f10309n) {
                    bf2.m1136e();
                    return null;
                }
                this.f8663i = i3 + 1;
                this.f8664j = i3;
                Object[] objArr = g05Var3.f10305j;
                objArr.getClass();
                Object obj2 = objArr[this.f8664j];
                m3229d();
                return obj2;
        }
    }
}
