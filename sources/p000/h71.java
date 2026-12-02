package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h71 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12295i;

    /* JADX INFO: renamed from: j */
    public int f12296j;

    /* JADX INFO: renamed from: k */
    public String f12297k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ l71 f12298l;

    public h71(l71 l71Var, byte b) {
        this.f12295i = b;
        switch (b) {
            case 1:
                this.f12298l = l71Var;
                while (true) {
                    int i = this.f12296j;
                    l71 l71Var2 = this.f12298l;
                    if (i < l71Var2.f19248m) {
                        int i2 = l71Var2.f19247l[i];
                        if (i2 < 0 || l71Var2.f19244i[i2] == null) {
                            this.f12296j = i + 1;
                        }
                    }
                    break;
                }
                break;
            case 2:
                this.f12298l = l71Var;
                while (true) {
                    int i3 = this.f12296j;
                    l71 l71Var3 = this.f12298l;
                    if (i3 < l71Var3.f19248m) {
                        int i4 = l71Var3.f19247l[i3];
                        if (i4 < 0 || l71Var3.f19244i[i4] == null) {
                            this.f12296j = i3 + 1;
                        }
                    }
                    break;
                }
                break;
            default:
                this.f12298l = l71Var;
                while (true) {
                    int i5 = this.f12296j;
                    l71 l71Var4 = this.f12298l;
                    if (i5 < l71Var4.f19248m) {
                        int i6 = l71Var4.f19247l[i5];
                        if (i6 < 0 || l71Var4.f19244i[i6] == null) {
                            this.f12296j = i5 + 1;
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f12295i;
        l71 l71Var = this.f12298l;
        switch (b) {
            case 0:
                return this.f12296j < l71Var.f19248m;
            case 1:
                return this.f12296j < l71Var.f19248m;
            default:
                return this.f12296j < l71Var.f19248m;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i;
        int i2;
        int i3;
        byte b = this.f12295i;
        Object obj = null;
        l71 l71Var = this.f12298l;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    bf2.m1136e();
                    return null;
                }
                int i4 = l71Var.f19247l[this.f12296j];
                String str = l71Var.f19244i[i4];
                str.getClass();
                this.f12297k = str;
                Object obj2 = l71Var.f19245j[i4];
                obj2.getClass();
                j71 j71Var = new j71(l71Var, str, obj2);
                this.f12296j++;
                while (true) {
                    int i5 = this.f12296j;
                    if (i5 < l71Var.f19248m && ((i = l71Var.f19247l[i5]) < 0 || l71Var.f19244i[i] == null)) {
                        this.f12296j = i5 + 1;
                    }
                }
                return j71Var;
            case 1:
                if (!hasNext()) {
                    bf2.m1136e();
                    return null;
                }
                String str2 = l71Var.f19244i[l71Var.f19247l[this.f12296j]];
                str2.getClass();
                this.f12297k = str2;
                this.f12296j++;
                while (true) {
                    int i6 = this.f12296j;
                    if (i6 < l71Var.f19248m && ((i2 = l71Var.f19247l[i6]) < 0 || l71Var.f19244i[i2] == null)) {
                        this.f12296j = i6 + 1;
                    }
                }
                String str3 = this.f12297k;
                str3.getClass();
                return str3;
            default:
                if (hasNext()) {
                    int i7 = l71Var.f19247l[this.f12296j];
                    String str4 = l71Var.f19244i[i7];
                    str4.getClass();
                    this.f12297k = str4;
                    obj = l71Var.f19245j[i7];
                    obj.getClass();
                    this.f12296j++;
                    while (true) {
                        int i8 = this.f12296j;
                        if (i8 < l71Var.f19248m && ((i3 = l71Var.f19247l[i8]) < 0 || l71Var.f19244i[i3] == null)) {
                            this.f12296j = i8 + 1;
                        }
                    }
                } else {
                    bf2.m1136e();
                }
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.f12295i;
        l71 l71Var = this.f12298l;
        switch (b) {
            case 0:
                String str = this.f12297k;
                if (str == null) {
                    fr2.m3619r("next() must be called before remove()");
                } else {
                    l71Var.remove(str);
                    this.f12297k = null;
                }
                break;
            case 1:
                String str2 = this.f12297k;
                if (str2 == null) {
                    fr2.m3619r("next() must be called before remove()");
                } else {
                    l71Var.remove(str2);
                    this.f12297k = null;
                }
                break;
            default:
                String str3 = this.f12297k;
                if (str3 == null) {
                    fr2.m3619r("next() must be called before remove()");
                } else {
                    l71Var.remove(str3);
                    this.f12297k = null;
                }
                break;
        }
    }
}
