package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zy3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f44081a;

    /* JADX INFO: renamed from: b */
    public final lk3 f44082b;

    /* JADX INFO: renamed from: c */
    public final lk3 f44083c;

    /* JADX INFO: renamed from: d */
    public final lk3 f44084d;

    /* JADX INFO: renamed from: e */
    public final lk3 f44085e;

    /* JADX INFO: renamed from: f */
    public final Serializable f44086f;

    /* JADX WARN: Multi-variable type inference failed */
    public zy3(zy3[] zy3VarArr) {
        final byte b = 0;
        this.f44081a = (byte) 0;
        this.f44086f = zy3VarArr;
        int length = zy3VarArr.length;
        final lk3[] lk3VarArr = new lk3[length];
        for (int i = 0; i < length; i++) {
            lk3VarArr[i] = ((zy3[]) this.f44086f)[i].m13157b();
        }
        final byte b2 = 1;
        this.f44082b = new lk3(new m83() { // from class: lj9
            @Override // p000.m83
            /* JADX INFO: renamed from: o */
            public final Object mo5o(Object obj, Object obj2) {
                float fM4251t;
                byte b3 = b2;
                lk3[] lk3VarArr2 = lk3VarArr;
                k36 k36Var = (k36) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fM4251t = gp4.m4251t(k36Var, false, lk3VarArr2, fFloatValue);
                        break;
                    default:
                        fM4251t = gp4.m4251t(k36Var, true, lk3VarArr2, fFloatValue);
                        break;
                }
                return Float.valueOf(fM4251t);
            }
        }, (byte) 1);
        int length2 = ((zy3[]) this.f44086f).length;
        final lk3[] lk3VarArr2 = new lk3[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            lk3VarArr2[i2] = ((zy3[]) this.f44086f)[i2].m13159d();
        }
        this.f44083c = new lk3(new m83() { // from class: kk3
            @Override // p000.m83
            /* JADX INFO: renamed from: o */
            public final Object mo5o(Object obj, Object obj2) {
                float fM4251t;
                byte b3 = b2;
                lk3[] lk3VarArr3 = lk3VarArr2;
                k36 k36Var = (k36) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fM4251t = gp4.m4251t(k36Var, false, lk3VarArr3, fFloatValue);
                        break;
                    default:
                        fM4251t = gp4.m4251t(k36Var, true, lk3VarArr3, fFloatValue);
                        break;
                }
                return Float.valueOf(fM4251t);
            }
        }, (byte) 0);
        int length3 = ((zy3[]) this.f44086f).length;
        final lk3[] lk3VarArr3 = new lk3[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            lk3VarArr3[i3] = ((zy3[]) this.f44086f)[i3].m13158c();
        }
        this.f44084d = new lk3(new m83() { // from class: lj9
            @Override // p000.m83
            /* JADX INFO: renamed from: o */
            public final Object mo5o(Object obj, Object obj2) {
                float fM4251t;
                byte b3 = b;
                lk3[] lk3VarArr4 = lk3VarArr3;
                k36 k36Var = (k36) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fM4251t = gp4.m4251t(k36Var, false, lk3VarArr4, fFloatValue);
                        break;
                    default:
                        fM4251t = gp4.m4251t(k36Var, true, lk3VarArr4, fFloatValue);
                        break;
                }
                return Float.valueOf(fM4251t);
            }
        }, (byte) 1);
        int length4 = ((zy3[]) this.f44086f).length;
        final lk3[] lk3VarArr4 = new lk3[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            lk3VarArr4[i4] = ((zy3[]) this.f44086f)[i4].m13156a();
        }
        this.f44085e = new lk3(new m83() { // from class: kk3
            @Override // p000.m83
            /* JADX INFO: renamed from: o */
            public final Object mo5o(Object obj, Object obj2) {
                float fM4251t;
                byte b3 = b;
                lk3[] lk3VarArr5 = lk3VarArr4;
                k36 k36Var = (k36) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fM4251t = gp4.m4251t(k36Var, false, lk3VarArr5, fFloatValue);
                        break;
                    default:
                        fM4251t = gp4.m4251t(k36Var, true, lk3VarArr5, fFloatValue);
                        break;
                }
                return Float.valueOf(fM4251t);
            }
        }, (byte) 0);
    }

    /* JADX INFO: renamed from: a */
    public final lk3 m13156a() {
        byte b = this.f44081a;
        return this.f44085e;
    }

    /* JADX INFO: renamed from: b */
    public final lk3 m13157b() {
        byte b = this.f44081a;
        return this.f44082b;
    }

    /* JADX INFO: renamed from: c */
    public final lk3 m13158c() {
        byte b = this.f44081a;
        return this.f44084d;
    }

    /* JADX INFO: renamed from: d */
    public final lk3 m13159d() {
        byte b = this.f44081a;
        return this.f44083c;
    }

    public final String toString() {
        byte b = this.f44081a;
        Object obj = this.f44086f;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "innermostOf(");
                int i = 0;
                for (zy3 zy3Var : (zy3[]) obj) {
                    i++;
                    if (i > 1) {
                        sb.append((CharSequence) ", ");
                    }
                    s85.m9658e(sb, zy3Var, null);
                }
                sb.append((CharSequence) ")");
                return sb.toString();
            default:
                return ml1.m7224l("RectRulers(", (String) obj, ")");
        }
    }

    public zy3(String str) {
        this.f44081a = (byte) 1;
        this.f44086f = str;
        this.f44082b = new lk3(null, (byte) 1);
        this.f44083c = new lk3(null, (byte) 0);
        this.f44084d = new lk3(null, (byte) 1);
        this.f44085e = new lk3(null, (byte) 0);
    }
}
