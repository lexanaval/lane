package p000;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nl4 {

    /* JADX INFO: renamed from: a */
    public boolean f24020a;

    /* JADX INFO: renamed from: b */
    public boolean f24021b;

    /* JADX INFO: renamed from: c */
    public final Object f24022c;

    /* JADX INFO: renamed from: d */
    public final Object f24023d;

    /* JADX INFO: renamed from: e */
    public final Object f24024e;

    /* JADX INFO: renamed from: f */
    public final Serializable f24025f;

    /* JADX INFO: renamed from: g */
    public final Object f24026g;

    /* JADX INFO: renamed from: h */
    public final Object f24027h;

    /* JADX INFO: renamed from: i */
    public Object f24028i;

    /* JADX INFO: renamed from: j */
    public Object f24029j;

    /* JADX WARN: Type inference failed for: r0v3, types: [float[], java.io.Serializable] */
    public nl4(SurfaceTexture surfaceTexture) {
        this.f24022c = surfaceTexture;
        HandlerThread handlerThread = new HandlerThread("Lane atmosphere EGL");
        handlerThread.start();
        this.f24023d = handlerThread;
        this.f24024e = new Handler(handlerThread.getLooper());
        this.f24025f = new float[20];
        this.f24026g = new j33();
        this.f24027h = new Surface(surfaceTexture);
        this.f24029j = new uo8(this, (byte) 0);
    }

    /* JADX INFO: renamed from: i */
    public static List m7609i(ArrayList arrayList) {
        return xb1.m12032L0(arrayList, new j70(new j70(new j70(new j70(new j70(new vk4((byte) 1), (byte) 15), (byte) 11), (byte) 12), (byte) 13), (byte) 14));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m7610a(pn1 pn1Var) throws Throwable {
        al4 al4Var;
        if (pn1Var instanceof al4) {
            al4Var = (al4) pn1Var;
            int i = al4Var.f1015n;
            if ((i & Integer.MIN_VALUE) != 0) {
                al4Var.f1015n = i - Integer.MIN_VALUE;
            } else {
                al4Var = new al4(this, pn1Var);
            }
        } else {
            al4Var = new al4(this, pn1Var);
        }
        Object objM7611b = al4Var.f1013l;
        int i2 = al4Var.f1015n;
        if (i2 == 0) {
            yy4.m12769w(objM7611b);
            al4Var.f1015n = 1;
            objM7611b = m7611b(al4Var);
            Object obj = ap1.f1423i;
            if (objM7611b == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM7611b);
        }
        wl4 wl4Var = (wl4) objM7611b;
        if (wl4Var != null) {
            return wl4Var.f38933a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:13:0x0029, B:27:0x0065, B:30:0x006b, B:32:0x007b, B:34:0x007f, B:36:0x0084, B:35:0x0082), top: B:46:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0082 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:13:0x0029, B:27:0x0065, B:30:0x006b, B:32:0x007b, B:34:0x007f, B:36:0x0084, B:35:0x0082), top: B:46:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m7611b(pn1 pn1Var) throws Throwable {
        bl4 bl4Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        wl4 wl4Var;
        yk4 yk4Var;
        am4 am4Var;
        if (pn1Var instanceof bl4) {
            bl4Var = (bl4) pn1Var;
            int i = bl4Var.f2914o;
            if ((i & Integer.MIN_VALUE) != 0) {
                bl4Var.f2914o = i - Integer.MIN_VALUE;
            } else {
                bl4Var = new bl4(this, pn1Var);
            }
        } else {
            bl4Var = new bl4(this, pn1Var);
        }
        Object obj = bl4Var.f2912m;
        int i2 = bl4Var.f2914o;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f24027h;
                bl4Var.f2911l = xf5Var;
                bl4Var.f2914o = 1;
                if (xf5Var.mo11012f(bl4Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = bl4Var.f2911l;
                try {
                    yy4.m12769w(obj);
                    yk4Var = (yk4) obj;
                    if (yk4Var == null) {
                        xf5Var = xf5Var2;
                        wl4Var = null;
                    } else {
                        if (!((Boolean) ((w73) this.f24024e).mo240b()).booleanValue() || yk4Var.f41992d) {
                            am4Var = am4.f1070k;
                        } else {
                            am4Var = am4.f1068i;
                        }
                        wl4Var = new wl4(yk4Var.f41991c, am4Var);
                        xf5Var = xf5Var2;
                    }
                    xf5Var.mo11013g(null);
                    return wl4Var;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = bl4Var.f2911l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            zk4 zk4VarM7623o = m7623o();
            String str = zk4VarM7623o.f43501a;
            if (str != null) {
                long j = zk4VarM7623o.f43502b;
                bl4Var.f2911l = xf5Var;
                bl4Var.f2914o = 2;
                Object objM7621m = m7621m(str, j, bl4Var);
                if (objM7621m != obj2) {
                    xf5Var2 = xf5Var;
                    obj = objM7621m;
                    yk4Var = (yk4) obj;
                    if (yk4Var == null) {
                        xf5Var = xf5Var2;
                        wl4Var = null;
                    } else {
                        if (((Boolean) ((w73) this.f24024e).mo240b()).booleanValue()) {
                            am4Var = am4.f1070k;
                        } else {
                            am4Var = am4.f1070k;
                        }
                        wl4Var = new wl4(yk4Var.f41991c, am4Var);
                        xf5Var = xf5Var2;
                    }
                }
                return obj2;
            }
            wl4Var = null;
            xf5Var.mo11013g(null);
            return wl4Var;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m7612c(boolean z, nn1 nn1Var) {
        cl4 cl4Var;
        if (nn1Var instanceof cl4) {
            cl4Var = (cl4) nn1Var;
            int i = cl4Var.f4612n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cl4Var.f4612n = i - Integer.MIN_VALUE;
            } else {
                cl4Var = new cl4(this, nn1Var);
            }
        } else {
            cl4Var = new cl4(this, nn1Var);
        }
        Object objM7613d = cl4Var.f4610l;
        int i2 = cl4Var.f4612n;
        if (i2 == 0) {
            yy4.m12769w(objM7613d);
            cl4Var.f4612n = 1;
            objM7613d = m7613d(z, cl4Var);
            Object obj = ap1.f1423i;
            if (objM7613d == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM7613d);
        }
        qq7 qq7Var = (qq7) objM7613d;
        if (qq7Var instanceof pq7) {
            return new pq7(((wl4) ((pq7) qq7Var).f27693a).f38933a);
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ea A[Catch: all -> 0x02c9, TryCatch #4 {all -> 0x02c9, blocks: (B:129:0x0280, B:124:0x0269, B:126:0x0275, B:127:0x027b, B:99:0x01e4, B:101:0x01ea, B:102:0x01f4, B:146:0x02c8), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01f4 A[Catch: all -> 0x02c9, TRY_LEAVE, TryCatch #4 {all -> 0x02c9, blocks: (B:129:0x0280, B:124:0x0269, B:126:0x0275, B:127:0x027b, B:99:0x01e4, B:101:0x01ea, B:102:0x01f4, B:146:0x02c8), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0207  */
    /* JADX WARN: Code duplicated, block: B:108:0x020d A[Catch: all -> 0x02cf, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x022c A[Catch: all -> 0x02cf, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x022f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0232 A[Catch: all -> 0x02cf, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x023a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0241 A[Catch: all -> 0x02cf, TRY_LEAVE, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0275 A[Catch: all -> 0x02c9, TryCatch #4 {all -> 0x02c9, blocks: (B:129:0x0280, B:124:0x0269, B:126:0x0275, B:127:0x027b, B:99:0x01e4, B:101:0x01ea, B:102:0x01f4, B:146:0x02c8), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x027b A[Catch: all -> 0x02c9, TryCatch #4 {all -> 0x02c9, blocks: (B:129:0x0280, B:124:0x0269, B:126:0x0275, B:127:0x027b, B:99:0x01e4, B:101:0x01ea, B:102:0x01f4, B:146:0x02c8), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0281 A[Catch: all -> 0x02cf, TRY_ENTER, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x028c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x02a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x02a7 A[Catch: all -> 0x02cf, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c0 A[Catch: all -> 0x02cf, TRY_ENTER, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe A[Catch: all -> 0x0155, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x0155, blocks: (B:57:0x00fe, B:63:0x011a, B:64:0x0120, B:66:0x0137, B:69:0x013d, B:71:0x0143, B:72:0x0145, B:48:0x00d1), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0106  */
    /* JADX WARN: Code duplicated, block: B:62:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x011a A[Catch: all -> 0x0155, TRY_ENTER, TryCatch #7 {all -> 0x0155, blocks: (B:57:0x00fe, B:63:0x011a, B:64:0x0120, B:66:0x0137, B:69:0x013d, B:71:0x0143, B:72:0x0145, B:48:0x00d1), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0120 A[Catch: all -> 0x0155, TryCatch #7 {all -> 0x0155, blocks: (B:57:0x00fe, B:63:0x011a, B:64:0x0120, B:66:0x0137, B:69:0x013d, B:71:0x0143, B:72:0x0145, B:48:0x00d1), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x0177 A[Catch: Exception -> 0x0184, CancellationException -> 0x02c6, all -> 0x02cf, TRY_LEAVE, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01a2 A[Catch: all -> 0x02cf, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01ac A[Catch: all -> 0x02cf, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01b0 A[Catch: all -> 0x02cf, TRY_LEAVE, TryCatch #5 {all -> 0x02cf, blocks: (B:81:0x0173, B:83:0x0177, B:91:0x0196, B:93:0x01a2, B:94:0x01ac, B:96:0x01b0, B:106:0x0209, B:108:0x020d, B:110:0x022c, B:113:0x0232, B:115:0x023b, B:117:0x0241, B:118:0x0249, B:130:0x0281, B:133:0x028e, B:135:0x02a7, B:137:0x02b8, B:142:0x02c0, B:143:0x02c5, B:90:0x0189, B:55:0x00f5, B:60:0x0108, B:77:0x0157, B:79:0x016d, B:46:0x00c9, B:51:0x00da), top: B:159:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01e2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [xf5] */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.lang.Object, nl4] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [dl4, nn1, pn1] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v23, types: [xf5] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v7, types: [fs7] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [xf5] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3, types: [xf5] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [xf5] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [vf5] */
    /* JADX INFO: renamed from: d */
    public final Object m7613d(boolean z, nn1 nn1Var) throws Throwable {
        ?? dl4Var;
        Object obj;
        ?? r2;
        boolean z2;
        ?? r7;
        zk4 zk4Var;
        String str;
        qq7 nq7Var;
        ?? r8;
        Object obj2;
        ?? r9;
        yk4 yk4Var;
        ap1 ap1Var;
        zk4 zk4Var2;
        qq7 qq7Var;
        ?? r3;
        ?? r4;
        ?? r10;
        zk4 zk4Var3;
        yk4 yk4Var2;
        ?? r5;
        ?? r11;
        ?? r12;
        boolean z3;
        String str2;
        List listM13005E;
        InterfaceC0518ny interfaceC0518ny;
        pk5 pk5Var;
        Integer num;
        yk4 yk4VarM12662a;
        ?? r6;
        qq7 nq7Var2;
        if (nn1Var instanceof dl4) {
            dl4 dl4Var2 = (dl4) nn1Var;
            int i = dl4Var2.f6334t;
            if ((i & Integer.MIN_VALUE) != 0) {
                dl4Var2.f6334t = i - Integer.MIN_VALUE;
                dl4Var = dl4Var2;
            } else {
                dl4Var = new dl4(this, nn1Var);
            }
        } else {
            dl4Var = new dl4(this, nn1Var);
        }
        qo1 qo1Var = dl4Var.f27540j;
        Object objM9501P = dl4Var.f6332r;
        int i2 = dl4Var.f6334t;
        am4 am4Var = am4.f1070k;
        qk5 qk5Var = qk5.f28926i;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var2 = ap1.f1423i;
        try {
            try {
                try {
                    if (i2 == 0) {
                        yy4.m12769w(objM9501P);
                        ?? r0 = (xf5) this.f24027h;
                        dl4Var.f6327m = r0;
                        z2 = z;
                        dl4Var.f6326l = z2;
                        dl4Var.f6334t = 1;
                        if (r0.mo11012f(dl4Var) != ap1Var2) {
                            r7 = r0;
                        }
                        return ap1Var2;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            z2 = dl4Var.f6326l;
                            String str3 = (String) dl4Var.f6329o;
                            zk4Var = dl4Var.f6328n;
                            xf5 xf5Var = dl4Var.f6327m;
                            try {
                                yy4.m12769w(objM9501P);
                                str = str3;
                                r9 = xf5Var;
                                yk4Var = (yk4) objM9501P;
                                if (m7615f(zk4Var)) {
                                    sk5Var = sk5Var;
                                    if (!((Boolean) ((w73) this.f24024e).mo240b()).booleanValue()) {
                                        if (yk4Var == null) {
                                            nq7Var = new nq7(qk5Var);
                                            r8 = r9;
                                        } else {
                                            yk4 yk4VarM12662a2 = yk4.m12662a(yk4Var, null, true, 7);
                                            this.f24028i = yk4VarM12662a2;
                                            nq7Var = new pq7(new wl4(yk4VarM12662a2.f41991c, am4Var));
                                            r8 = r9;
                                        }
                                    } else {
                                        if (!z2 || this.f24020a || yk4Var == null) {
                                            try {
                                                try {
                                                    C0045b4 c0045b4 = new C0045b4(this, null, (byte) 27);
                                                    dl4Var.f6327m = r9;
                                                    dl4Var.f6328n = zk4Var;
                                                    dl4Var.f6329o = yk4Var;
                                                    dl4Var.f6330p = str;
                                                    dl4Var.f6326l = z2;
                                                    dl4Var.f6334t = 3;
                                                    ap1Var = ap1Var2;
                                                    try {
                                                        objM9501P = s05.m9501P(4500L, c0045b4, dl4Var);
                                                        r9 = r9;
                                                        if (objM9501P == ap1Var) {
                                                            return ap1Var;
                                                        }
                                                        nq7Var2 = (qq7) objM9501P;
                                                        if (nq7Var2 == null) {
                                                            nq7Var2 = new nq7(qk5Var);
                                                        }
                                                        boolean z4 = z2;
                                                        qq7Var = nq7Var2;
                                                        z3 = z4;
                                                        r12 = r9;
                                                    } catch (Exception e) {
                                                        e = e;
                                                        nq7 nq7Var3 = new nq7(new tk5(e));
                                                        z3 = z2;
                                                        qq7Var = nq7Var3;
                                                        r12 = r9;
                                                    }
                                                } catch (CancellationException e2) {
                                                    throw e2;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                ap1Var = ap1Var2;
                                                nq7 nq7Var4 = new nq7(new tk5(e));
                                                z3 = z2;
                                                qq7Var = nq7Var4;
                                                r12 = r9;
                                            }
                                            str2 = str;
                                            qo1Var.getClass();
                                            b04.m782t(qo1Var);
                                            if (!m7615f(zk4Var)) {
                                                this.f24028i = null;
                                                nq7Var = new nq7(sk5Var);
                                                r10 = r12;
                                            } else if (qq7Var instanceof pq7) {
                                                this.f24021b = false;
                                                this.f24020a = false;
                                                yk4Var2 = new yk4(str2, zk4Var.f43502b, (zl4) ((pq7) qq7Var).f27693a, false);
                                                this.f24028i = yk4Var2;
                                                dl4Var.f6327m = r12;
                                                dl4Var.f6328n = zk4Var;
                                                dl4Var.f6329o = null;
                                                dl4Var.f6330p = null;
                                                dl4Var.f6331q = yk4Var2;
                                                dl4Var.f6326l = z3;
                                                dl4Var.f6334t = 4;
                                                if (m7618j(yk4Var2, dl4Var) == ap1Var) {
                                                    return ap1Var;
                                                }
                                                r5 = r12;
                                                zk4Var3 = zk4Var;
                                                if (m7615f(zk4Var3)) {
                                                    nq7Var = new pq7(new wl4(yk4Var2.f41991c, am4.f1069j));
                                                    r4 = r5;
                                                } else {
                                                    this.f24028i = null;
                                                    nq7Var = new nq7(sk5Var);
                                                    r4 = r5;
                                                }
                                                r10 = r4;
                                            } else {
                                                if (!(qq7Var instanceof nq7)) {
                                                    throw new sf1();
                                                }
                                                listM13005E = zl5.m13005E(new Integer(401), new Integer(403));
                                                interfaceC0518ny = ((nq7) qq7Var).f24238a;
                                                if (interfaceC0518ny instanceof pk5) {
                                                    pk5Var = (pk5) interfaceC0518ny;
                                                } else {
                                                    pk5Var = null;
                                                }
                                                if (pk5Var != null) {
                                                    num = new Integer(pk5Var.f27406i);
                                                } else {
                                                    num = null;
                                                }
                                                if (xb1.m12051b0(listM13005E, num)) {
                                                    this.f24028i = null;
                                                    this.f24021b = true;
                                                    this.f24020a = true;
                                                    r6 = (fs7) this.f24026g;
                                                    dl4Var.f6327m = r12;
                                                    dl4Var.f6328n = zk4Var;
                                                    dl4Var.f6329o = null;
                                                    dl4Var.f6330p = null;
                                                    dl4Var.f6331q = qq7Var;
                                                    dl4Var.f6326l = z3;
                                                    dl4Var.f6334t = 5;
                                                    if (r6.m3654b(str2, dl4Var) == ap1Var) {
                                                        return ap1Var;
                                                    }
                                                    r3 = r12;
                                                    zk4Var2 = zk4Var;
                                                    qo1Var.getClass();
                                                    b04.m782t(qo1Var);
                                                    if (m7615f(zk4Var2)) {
                                                        nq7Var = (nq7) qq7Var;
                                                        r4 = r3;
                                                    } else {
                                                        nq7Var = new nq7(sk5Var);
                                                        r4 = r3;
                                                    }
                                                    r10 = r4;
                                                } else if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                                    if (yk4Var != null) {
                                                        yk4VarM12662a = yk4.m12662a(yk4Var, null, z14.m12812k(((nq7) qq7Var).f24238a, qk5Var), 7);
                                                    } else {
                                                        yk4VarM12662a = null;
                                                    }
                                                    this.f24028i = yk4VarM12662a;
                                                    nq7Var = qq7Var;
                                                    r10 = r12;
                                                } else {
                                                    if (yk4Var != null) {
                                                        yk4VarM12662a = yk4.m12662a(yk4Var, null, z14.m12812k(((nq7) qq7Var).f24238a, qk5Var), 7);
                                                    } else {
                                                        yk4VarM12662a = null;
                                                    }
                                                    this.f24028i = yk4VarM12662a;
                                                    nq7Var = qq7Var;
                                                    r10 = r12;
                                                }
                                            }
                                            obj2 = null;
                                            r11 = r10;
                                            r11.mo11013g(obj2);
                                            return nq7Var;
                                        }
                                        if (!yk4Var.f41992d) {
                                            am4Var = am4.f1068i;
                                        }
                                        nq7Var = new pq7(new wl4(yk4Var.f41991c, am4Var));
                                        r8 = r9;
                                    }
                                } else {
                                    nq7Var = new nq7(sk5Var);
                                    r8 = r9;
                                }
                                obj2 = null;
                                r11 = r8;
                                r11.mo11013g(obj2);
                                return nq7Var;
                            } catch (Throwable th) {
                                th = th;
                                dl4Var = xf5Var;
                            }
                        } else {
                            if (i2 == 3) {
                                z2 = dl4Var.f6326l;
                                String str4 = dl4Var.f6330p;
                                yk4 yk4Var3 = (yk4) dl4Var.f6329o;
                                zk4 zk4Var4 = dl4Var.f6328n;
                                xf5 xf5Var2 = dl4Var.f6327m;
                                try {
                                    yy4.m12769w(objM9501P);
                                    zk4Var = zk4Var4;
                                    r9 = xf5Var2;
                                    yk4Var = yk4Var3;
                                    str = str4;
                                    ap1Var = ap1Var2;
                                    nq7Var2 = (qq7) objM9501P;
                                    if (nq7Var2 == null) {
                                        nq7Var2 = new nq7(qk5Var);
                                    }
                                    boolean z5 = z2;
                                    qq7Var = nq7Var2;
                                    z3 = z5;
                                    r12 = r9;
                                } catch (CancellationException e4) {
                                    throw e4;
                                } catch (Exception e5) {
                                    e = e5;
                                    zk4Var = zk4Var4;
                                    r9 = xf5Var2;
                                    yk4Var = yk4Var3;
                                    str = str4;
                                    ap1Var = ap1Var2;
                                    nq7 nq7Var5 = new nq7(new tk5(e));
                                    z3 = z2;
                                    qq7Var = nq7Var5;
                                    r12 = r9;
                                } catch (Throwable th2) {
                                    th = th2;
                                    dl4Var = xf5Var2;
                                }
                                str2 = str;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (!m7615f(zk4Var)) {
                                    this.f24028i = null;
                                    nq7Var = new nq7(sk5Var);
                                    r10 = r12;
                                } else if (qq7Var instanceof pq7) {
                                    this.f24021b = false;
                                    this.f24020a = false;
                                    yk4Var2 = new yk4(str2, zk4Var.f43502b, (zl4) ((pq7) qq7Var).f27693a, false);
                                    this.f24028i = yk4Var2;
                                    dl4Var.f6327m = r12;
                                    dl4Var.f6328n = zk4Var;
                                    dl4Var.f6329o = null;
                                    dl4Var.f6330p = null;
                                    dl4Var.f6331q = yk4Var2;
                                    dl4Var.f6326l = z3;
                                    dl4Var.f6334t = 4;
                                    if (m7618j(yk4Var2, dl4Var) == ap1Var) {
                                        return ap1Var;
                                    }
                                    r5 = r12;
                                    zk4Var3 = zk4Var;
                                    if (m7615f(zk4Var3)) {
                                        this.f24028i = null;
                                        nq7Var = new nq7(sk5Var);
                                        r4 = r5;
                                    } else {
                                        nq7Var = new pq7(new wl4(yk4Var2.f41991c, am4.f1069j));
                                        r4 = r5;
                                    }
                                    r10 = r4;
                                } else {
                                    if (!(qq7Var instanceof nq7)) {
                                        throw new sf1();
                                    }
                                    listM13005E = zl5.m13005E(new Integer(401), new Integer(403));
                                    interfaceC0518ny = ((nq7) qq7Var).f24238a;
                                    if (interfaceC0518ny instanceof pk5) {
                                        pk5Var = (pk5) interfaceC0518ny;
                                    } else {
                                        pk5Var = null;
                                    }
                                    if (pk5Var != null) {
                                        num = new Integer(pk5Var.f27406i);
                                    } else {
                                        num = null;
                                    }
                                    if (xb1.m12051b0(listM13005E, num)) {
                                        this.f24028i = null;
                                        this.f24021b = true;
                                        this.f24020a = true;
                                        try {
                                            r6 = (fs7) this.f24026g;
                                            dl4Var.f6327m = r12;
                                            dl4Var.f6328n = zk4Var;
                                            dl4Var.f6329o = null;
                                            dl4Var.f6330p = null;
                                            dl4Var.f6331q = qq7Var;
                                            dl4Var.f6326l = z3;
                                            dl4Var.f6334t = 5;
                                            if (r6.m3654b(str2, dl4Var) == ap1Var) {
                                                return ap1Var;
                                            }
                                        } catch (CancellationException e6) {
                                            throw e6;
                                        } catch (Exception unused) {
                                        }
                                        r3 = r12;
                                        zk4Var2 = zk4Var;
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        if (m7615f(zk4Var2)) {
                                            nq7Var = new nq7(sk5Var);
                                            r4 = r3;
                                        } else {
                                            nq7Var = (nq7) qq7Var;
                                            r4 = r3;
                                        }
                                        r10 = r4;
                                    } else if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var) || yk4Var == null) {
                                        if (yk4Var != null) {
                                            yk4VarM12662a = yk4.m12662a(yk4Var, null, z14.m12812k(((nq7) qq7Var).f24238a, qk5Var), 7);
                                        } else {
                                            yk4VarM12662a = null;
                                        }
                                        this.f24028i = yk4VarM12662a;
                                        nq7Var = qq7Var;
                                        r10 = r12;
                                    } else {
                                        yk4 yk4VarM12662a3 = yk4.m12662a(yk4Var, null, true, 7);
                                        this.f24028i = yk4VarM12662a3;
                                        nq7Var = new pq7(new wl4(yk4VarM12662a3.f41991c, am4Var));
                                        r10 = r12;
                                    }
                                }
                                obj2 = null;
                                r11 = r10;
                                r11.mo11013g(obj2);
                                return nq7Var;
                            }
                            try {
                                if (i2 == 4) {
                                    yk4Var2 = (yk4) dl4Var.f6331q;
                                    zk4Var3 = dl4Var.f6328n;
                                    xf5 xf5Var3 = dl4Var.f6327m;
                                    yy4.m12769w(objM9501P);
                                    r5 = xf5Var3;
                                    if (m7615f(zk4Var3)) {
                                        this.f24028i = null;
                                        nq7Var = new nq7(sk5Var);
                                        r4 = r5;
                                    } else {
                                        nq7Var = new pq7(new wl4(yk4Var2.f41991c, am4.f1069j));
                                        r4 = r5;
                                    }
                                    r10 = r4;
                                    obj2 = null;
                                    r11 = r10;
                                    r11.mo11013g(obj2);
                                    return nq7Var;
                                }
                                if (i2 != 5) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                qq7Var = (qq7) dl4Var.f6331q;
                                zk4Var2 = dl4Var.f6328n;
                                r3 = dl4Var.f6327m;
                                try {
                                    yy4.m12769w(objM9501P);
                                } catch (CancellationException e7) {
                                    throw e7;
                                } catch (Exception unused2) {
                                }
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (m7615f(zk4Var2)) {
                                    nq7Var = new nq7(sk5Var);
                                    r4 = r3;
                                } else {
                                    nq7Var = (nq7) qq7Var;
                                    r4 = r3;
                                }
                                r10 = r4;
                                obj2 = null;
                                r11 = r10;
                                r11.mo11013g(obj2);
                                return nq7Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        obj = null;
                        r2 = dl4Var;
                        r2.mo11013g(obj);
                        throw th;
                    }
                    z2 = dl4Var.f6326l;
                    xf5 xf5Var4 = dl4Var.f6327m;
                    yy4.m12769w(objM9501P);
                    r7 = xf5Var4;
                    zk4 zk4VarM7623o = m7623o();
                    String str5 = zk4VarM7623o.f43501a;
                    if (str5 != null) {
                        long j = zk4VarM7623o.f43502b;
                        dl4Var.f6327m = r7;
                        dl4Var.f6328n = zk4VarM7623o;
                        dl4Var.f6329o = str5;
                        dl4Var.f6326l = z2;
                        dl4Var.f6334t = 2;
                        Object objM7621m = m7621m(str5, j, dl4Var);
                        if (objM7621m != ap1Var2) {
                            zk4Var = zk4VarM7623o;
                            objM9501P = objM7621m;
                            str = str5;
                            r9 = r7;
                            yk4Var = (yk4) objM9501P;
                            if (m7615f(zk4Var)) {
                                nq7Var = new nq7(sk5Var);
                                r8 = r9;
                            } else {
                                sk5Var = sk5Var;
                                if (!((Boolean) ((w73) this.f24024e).mo240b()).booleanValue()) {
                                    if (z2) {
                                    }
                                    C0045b4 c0045b5 = new C0045b4(this, null, (byte) 27);
                                    dl4Var.f6327m = r9;
                                    dl4Var.f6328n = zk4Var;
                                    dl4Var.f6329o = yk4Var;
                                    dl4Var.f6330p = str;
                                    dl4Var.f6326l = z2;
                                    dl4Var.f6334t = 3;
                                    ap1Var = ap1Var2;
                                    objM9501P = s05.m9501P(4500L, c0045b5, dl4Var);
                                    r9 = r9;
                                    if (objM9501P == ap1Var) {
                                        return ap1Var;
                                    }
                                    nq7Var2 = (qq7) objM9501P;
                                    if (nq7Var2 == null) {
                                        nq7Var2 = new nq7(qk5Var);
                                    }
                                    boolean z6 = z2;
                                    qq7Var = nq7Var2;
                                    z3 = z6;
                                    r12 = r9;
                                    str2 = str;
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (!m7615f(zk4Var)) {
                                        this.f24028i = null;
                                        nq7Var = new nq7(sk5Var);
                                        r10 = r12;
                                    } else if (qq7Var instanceof pq7) {
                                        this.f24021b = false;
                                        this.f24020a = false;
                                        yk4Var2 = new yk4(str2, zk4Var.f43502b, (zl4) ((pq7) qq7Var).f27693a, false);
                                        this.f24028i = yk4Var2;
                                        dl4Var.f6327m = r12;
                                        dl4Var.f6328n = zk4Var;
                                        dl4Var.f6329o = null;
                                        dl4Var.f6330p = null;
                                        dl4Var.f6331q = yk4Var2;
                                        dl4Var.f6326l = z3;
                                        dl4Var.f6334t = 4;
                                        if (m7618j(yk4Var2, dl4Var) == ap1Var) {
                                            return ap1Var;
                                        }
                                        r5 = r12;
                                        zk4Var3 = zk4Var;
                                        if (m7615f(zk4Var3)) {
                                            this.f24028i = null;
                                            nq7Var = new nq7(sk5Var);
                                            r4 = r5;
                                        } else {
                                            nq7Var = new pq7(new wl4(yk4Var2.f41991c, am4.f1069j));
                                            r4 = r5;
                                        }
                                        r10 = r4;
                                    } else {
                                        if (!(qq7Var instanceof nq7)) {
                                            throw new sf1();
                                        }
                                        listM13005E = zl5.m13005E(new Integer(401), new Integer(403));
                                        interfaceC0518ny = ((nq7) qq7Var).f24238a;
                                        if (interfaceC0518ny instanceof pk5) {
                                            pk5Var = (pk5) interfaceC0518ny;
                                        } else {
                                            pk5Var = null;
                                        }
                                        if (pk5Var != null) {
                                            num = new Integer(pk5Var.f27406i);
                                        } else {
                                            num = null;
                                        }
                                        if (xb1.m12051b0(listM13005E, num)) {
                                            this.f24028i = null;
                                            this.f24021b = true;
                                            this.f24020a = true;
                                            r6 = (fs7) this.f24026g;
                                            dl4Var.f6327m = r12;
                                            dl4Var.f6328n = zk4Var;
                                            dl4Var.f6329o = null;
                                            dl4Var.f6330p = null;
                                            dl4Var.f6331q = qq7Var;
                                            dl4Var.f6326l = z3;
                                            dl4Var.f6334t = 5;
                                            if (r6.m3654b(str2, dl4Var) == ap1Var) {
                                                return ap1Var;
                                            }
                                            r3 = r12;
                                            zk4Var2 = zk4Var;
                                            qo1Var.getClass();
                                            b04.m782t(qo1Var);
                                            if (m7615f(zk4Var2)) {
                                                nq7Var = new nq7(sk5Var);
                                                r4 = r3;
                                            } else {
                                                nq7Var = (nq7) qq7Var;
                                                r4 = r3;
                                            }
                                            r10 = r4;
                                        } else if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                            if (yk4Var != null) {
                                                yk4VarM12662a = yk4.m12662a(yk4Var, null, z14.m12812k(((nq7) qq7Var).f24238a, qk5Var), 7);
                                            } else {
                                                yk4VarM12662a = null;
                                            }
                                            this.f24028i = yk4VarM12662a;
                                            nq7Var = qq7Var;
                                            r10 = r12;
                                        } else {
                                            if (yk4Var != null) {
                                                yk4VarM12662a = yk4.m12662a(yk4Var, null, z14.m12812k(((nq7) qq7Var).f24238a, qk5Var), 7);
                                            } else {
                                                yk4VarM12662a = null;
                                            }
                                            this.f24028i = yk4VarM12662a;
                                            nq7Var = qq7Var;
                                            r10 = r12;
                                        }
                                    }
                                    obj2 = null;
                                    r11 = r10;
                                    r11.mo11013g(obj2);
                                    return nq7Var;
                                }
                                if (yk4Var == null) {
                                    nq7Var = new nq7(qk5Var);
                                    r8 = r9;
                                } else {
                                    yk4 yk4VarM12662a4 = yk4.m12662a(yk4Var, null, true, 7);
                                    this.f24028i = yk4VarM12662a4;
                                    nq7Var = new pq7(new wl4(yk4VarM12662a4.f41991c, am4Var));
                                    r8 = r9;
                                }
                            }
                        }
                        return ap1Var2;
                    }
                    nq7Var = new nq7(sk5Var);
                    r8 = r7;
                    obj2 = null;
                    r11 = r8;
                    r11.mo11013g(obj2);
                    return nq7Var;
                } catch (Throwable th4) {
                    th = th4;
                    dl4Var = 5;
                }
            } catch (Throwable th5) {
                th = th5;
                dl4Var = 5;
                obj = null;
                r2 = dl4Var;
                r2.mo11013g(obj);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            obj = null;
            r2 = dl4Var;
            r2.mo11013g(obj);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m7614e(nn1 nn1Var) {
        el4 el4Var;
        xf5 xf5Var;
        if (nn1Var instanceof el4) {
            el4Var = (el4) nn1Var;
            int i = el4Var.f7943o;
            if ((i & Integer.MIN_VALUE) != 0) {
                el4Var.f7943o = i - Integer.MIN_VALUE;
            } else {
                el4Var = new el4(this, nn1Var);
            }
        } else {
            el4Var = new el4(this, nn1Var);
        }
        Object obj = el4Var.f7941m;
        int i2 = el4Var.f7943o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xf5 xf5Var2 = (xf5) this.f24027h;
            el4Var.f7940l = xf5Var2;
            el4Var.f7943o = 1;
            Object objMo11012f = xf5Var2.mo11012f(el4Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = el4Var.f7940l;
            yy4.m12769w(obj);
        }
        try {
            m7623o();
            this.f24020a = true;
            this.f24028i = null;
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7615f(zk4 zk4Var) {
        return z14.m12812k(((gf9) this.f24022c).mo240b(), zk4Var.f43501a) && ((Number) ((w73) this.f24023d).mo240b()).longValue() == zk4Var.f43502b;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7616g(yk4 yk4Var, String str, long j) {
        return z14.m12812k(((gf9) this.f24022c).mo240b(), str) && ((Number) ((w73) this.f24023d).mo240b()).longValue() == j && z14.m12812k(yk4Var.f41989a, str) && yk4Var.f41990b == j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m7617h(String str, long j, pn1 pn1Var) {
        fl4 fl4Var;
        if (pn1Var instanceof fl4) {
            fl4Var = (fl4) pn1Var;
            int i = fl4Var.f9564p;
            if ((i & Integer.MIN_VALUE) != 0) {
                fl4Var.f9564p = i - Integer.MIN_VALUE;
            } else {
                fl4Var = new fl4(this, pn1Var);
            }
        } else {
            fl4Var = new fl4(this, pn1Var);
        }
        Object objM7621m = fl4Var.f9562n;
        int i2 = fl4Var.f9564p;
        if (i2 == 0) {
            yy4.m12769w(objM7621m);
            zk4 zk4VarM7623o = m7623o();
            if (z14.m12812k(zk4VarM7623o.f43501a, str) && zk4VarM7623o.f43502b == j) {
                fl4Var.f9560l = str;
                fl4Var.f9561m = j;
                fl4Var.f9564p = 1;
                objM7621m = m7621m(str, j, fl4Var);
                Object obj = ap1.f1423i;
                if (objM7621m == obj) {
                    return obj;
                }
            }
            return null;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = fl4Var.f9561m;
        str = fl4Var.f9560l;
        yy4.m12769w(objM7621m);
        yk4 yk4Var = (yk4) objM7621m;
        if (yk4Var == null || !m7616g(yk4Var, str, j)) {
            return null;
        }
        return yk4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m7618j(yk4 yk4Var, nn1 nn1Var) {
        gl4 gl4Var;
        if (nn1Var instanceof gl4) {
            gl4Var = (gl4) nn1Var;
            int i = gl4Var.f11447o;
            if ((i & Integer.MIN_VALUE) != 0) {
                gl4Var.f11447o = i - Integer.MIN_VALUE;
            } else {
                gl4Var = new gl4(this, nn1Var);
            }
        } else {
            gl4Var = new gl4(this, nn1Var);
        }
        Object obj = gl4Var.f11445m;
        int i2 = gl4Var.f11447o;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                if (m7616g(yk4Var, yk4Var.f41989a, yk4Var.f41990b)) {
                    fs7 fs7Var = (fs7) this.f24026g;
                    String str = yk4Var.f41989a;
                    zl4 zl4Var = yk4Var.f41991c;
                    gl4Var.f11444l = yk4Var;
                    gl4Var.f11447o = 1;
                    Object objM3655c = fs7Var.m3655c(str, zl4Var, gl4Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM3655c == ap1Var) {
                        return ap1Var;
                    }
                }
                return dc9.f5870a;
            }
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yk4Var = gl4Var.f11444l;
            yy4.m12769w(obj);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        qo1 qo1Var = gl4Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!m7616g(yk4Var, yk4Var.f41989a, yk4Var.f41990b)) {
            this.f24028i = null;
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a3 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:32:0x009f, B:34:0x00a3, B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00c7, B:43:0x00cf, B:44:0x00d3, B:46:0x00df, B:48:0x00ed, B:50:0x00ff), top: B:68:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:32:0x009f, B:34:0x00a3, B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00c7, B:43:0x00cf, B:44:0x00d3, B:46:0x00df, B:48:0x00ed, B:50:0x00ff), top: B:68:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:32:0x009f, B:34:0x00a3, B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00c7, B:43:0x00cf, B:44:0x00d3, B:46:0x00df, B:48:0x00ed, B:50:0x00ff), top: B:68:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0115, code lost:
    
        if (m7620l(r1, r4, r2) == r8) goto L52;
     */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7619k(p000.fm4 r17, java.lang.String r18, java.lang.String r19, long r20, p000.pn1 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.nl4.m7619k(fm4, java.lang.String, java.lang.String, long, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: l */
    public final Object m7620l(yk4 yk4Var, zl4 zl4Var, pn1 pn1Var) {
        if (!m7616g(yk4Var, yk4Var.f41989a, yk4Var.f41990b)) {
            return dc9.f5870a;
        }
        yk4 yk4VarM12662a = yk4.m12662a(yk4Var, zl4Var, false, 11);
        this.f24028i = yk4VarM12662a;
        return m7618j(yk4VarM12662a, pn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m7621m(String str, long j, nn1 nn1Var) {
        il4 il4Var;
        zl4 zl4Var;
        if (nn1Var instanceof il4) {
            il4Var = (il4) nn1Var;
            int i = il4Var.f14739p;
            if ((i & Integer.MIN_VALUE) != 0) {
                il4Var.f14739p = i - Integer.MIN_VALUE;
            } else {
                il4Var = new il4(this, nn1Var);
            }
        } else {
            il4Var = new il4(this, nn1Var);
        }
        Object objM3653a = il4Var.f14737n;
        int i2 = il4Var.f14739p;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM3653a);
                if (this.f24021b) {
                    return null;
                }
                yk4 yk4Var = (yk4) this.f24028i;
                if (yk4Var != null) {
                    if (!m7616g(yk4Var, str, j)) {
                        yk4Var = null;
                    }
                    if (yk4Var != null) {
                        return yk4Var;
                    }
                }
                fs7 fs7Var = (fs7) this.f24026g;
                il4Var.f14735l = str;
                il4Var.f14736m = j;
                il4Var.f14739p = 1;
                objM3653a = fs7Var.m3653a(str, il4Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM3653a == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = il4Var.f14736m;
                str = il4Var.f14735l;
                yy4.m12769w(objM3653a);
            }
            zl4Var = (zl4) objM3653a;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            zl4Var = null;
        }
        String str2 = str;
        long j2 = j;
        qo1 qo1Var = il4Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!z14.m12812k(((gf9) this.f24022c).mo240b(), str2) || ((Number) ((w73) this.f24023d).mo240b()).longValue() != j2) {
            this.f24028i = null;
            return null;
        }
        if (zl4Var == null) {
            return null;
        }
        yk4 yk4Var2 = new yk4(str2, j2, zl4Var, ((Boolean) ((w73) this.f24024e).mo240b()).booleanValue());
        this.f24028i = yk4Var2;
        return yk4Var2;
    }

    /* JADX INFO: renamed from: n */
    public final void m7622n(float[] fArr) {
        synchronized (((float[]) this.f24025f)) {
            r00.m9119x(0, 14, fArr, (float[]) this.f24025f);
            if (!this.f24020a) {
                this.f24020a = true;
                ((Handler) this.f24024e).post((uo8) this.f24029j);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final zk4 m7623o() {
        zk4 zk4Var = new zk4(((Number) ((w73) this.f24023d).mo240b()).longValue(), (String) ((gf9) this.f24022c).mo240b());
        if (!z14.m12812k((zk4) this.f24029j, zk4Var)) {
            this.f24029j = zk4Var;
            this.f24028i = null;
            this.f24020a = false;
            this.f24021b = false;
        }
        return zk4Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[LOOP:2: B:49:0x00e8->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[LOOP:3: B:64:0x0142->B:123:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0 A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4 A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0117  */
    /* JADX WARN: Code duplicated, block: B:57:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0148 A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0166 A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0186 A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0195 A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a9 A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b8 A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01dd A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:33:0x00ac, B:35:0x00b0, B:37:0x00bc, B:39:0x00ca, B:41:0x00d2, B:43:0x00d8, B:46:0x00de, B:54:0x0101, B:58:0x011c, B:74:0x017a, B:76:0x0186, B:78:0x0195, B:80:0x019b, B:82:0x01a9, B:84:0x01b8, B:86:0x01be, B:88:0x01dd, B:90:0x01eb, B:48:0x00e4, B:49:0x00e8, B:51:0x00ee, B:61:0x0138, B:63:0x013e, B:64:0x0142, B:66:0x0148, B:68:0x0157, B:69:0x0160, B:71:0x0166, B:73:0x0176, B:30:0x0099), top: B:104:0x0099 }] */
    /* JADX INFO: renamed from: p */
    public final Object m7624p(za4 za4Var, boolean z, String str, long j, pn1 pn1Var) throws Throwable {
        jl4 jl4Var;
        String str2;
        boolean z2;
        xf5 xf5Var;
        long j2;
        za4 za4Var2;
        Object objM7617h;
        String str3;
        xf5 xf5Var2;
        yk4 yk4Var;
        zl4 zl4Var;
        List list;
        Iterator it;
        ul4 ul4Var;
        ArrayList arrayList;
        ul4 ul4Var2;
        ArrayList arrayList2;
        int size;
        int i;
        gf9 gf9Var;
        ArrayList arrayList3;
        int size2;
        int i2;
        ArrayList arrayListM12073x0;
        zl4 zl4VarM13000a;
        Object obj;
        Object obj2;
        Iterator it2;
        ul4 ul4Var3;
        String str4;
        String str5;
        Object obj3;
        w73 w73Var = (w73) this.f24023d;
        gf9 gf9Var2 = (gf9) this.f24022c;
        if (pn1Var instanceof jl4) {
            jl4Var = (jl4) pn1Var;
            int i3 = jl4Var.f16398s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jl4Var.f16398s = i3 - Integer.MIN_VALUE;
            } else {
                jl4Var = new jl4(this, pn1Var);
            }
        } else {
            jl4Var = new jl4(this, pn1Var);
        }
        Object obj4 = jl4Var.f16396q;
        int i4 = jl4Var.f16398s;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        long j3 = jl4Var.f16395p;
                        boolean z3 = jl4Var.f16394o;
                        xf5Var = jl4Var.f16393n;
                        str3 = jl4Var.f16392m;
                        za4Var2 = jl4Var.f16391l;
                        try {
                            yy4.m12769w(obj4);
                            objM7617h = obj4;
                            ap1Var = ap1Var;
                            j2 = j3;
                            z2 = z3;
                            yk4Var = (yk4) objM7617h;
                            if (yk4Var != null) {
                                zl4Var = yk4Var.f41991c;
                                if (z14.m12812k(gf9Var2.mo240b(), str3) && ((Number) w73Var.mo240b()).longValue() == j2 && z14.m12812k(yk4Var.f41989a, str3) && yk4Var.f41990b == j2) {
                                    list = zl4Var.f43537a;
                                    if (z2) {
                                        if (list != null || !list.isEmpty()) {
                                            it2 = list.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    ul4Var3 = (ul4) it2.next();
                                                    ul4Var3.getClass();
                                                    if (vv6.m11136v(ul4Var3, za4Var2)) {
                                                    }
                                                }
                                            }
                                        }
                                        fm4 fm4Var = fm4.f9594j;
                                        String str6 = za4Var2.f43073b;
                                        String str7 = za4Var2.f43072a;
                                        String str8 = za4Var2.f43076e;
                                        String str9 = za4Var2.f43074c;
                                        str4 = za4Var2.f43079h;
                                        if (nl8.m7654p0(str4)) {
                                            str5 = null;
                                        } else {
                                            str5 = str4;
                                        }
                                        arrayList = xb1.m12074y0(list, new ul4(fm4Var, str6, str7, str8, str9, null, null, str5, null));
                                        arrayList2 = new ArrayList();
                                        size = arrayList.size();
                                        i = 0;
                                        while (i < size) {
                                            obj2 = arrayList.get(i);
                                            i++;
                                            gf9 gf9Var3 = gf9Var2;
                                            if (((ul4) obj2).f35846f != null) {
                                                arrayList2.add(obj2);
                                            }
                                            gf9Var2 = gf9Var3;
                                        }
                                        gf9Var = gf9Var2;
                                        arrayList3 = new ArrayList();
                                        size2 = arrayList.size();
                                        i2 = 0;
                                        while (i2 < size2) {
                                            obj = arrayList.get(i2);
                                            i2++;
                                            ArrayList arrayList4 = arrayList;
                                            if (((ul4) obj).f35846f == null) {
                                                arrayList3.add(obj);
                                            }
                                            arrayList = arrayList4;
                                        }
                                        arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 2), (byte) 16)));
                                        if (z14.m12812k(gf9Var.mo240b(), str3) && ((Number) w73Var.mo240b()).longValue() == j2) {
                                            zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                            jl4Var.f16391l = null;
                                            jl4Var.f16392m = null;
                                            jl4Var.f16393n = xf5Var;
                                            jl4Var.f16394o = z2;
                                            jl4Var.f16395p = j2;
                                            jl4Var.f16398s = 3;
                                            if (m7620l(yk4Var, zl4VarM13000a, jl4Var) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                    } else if (list != null || !list.isEmpty()) {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                ul4Var = (ul4) it.next();
                                                ul4Var.getClass();
                                                if (vv6.m11136v(ul4Var, za4Var2)) {
                                                    arrayList = new ArrayList();
                                                    for (Object obj5 : list) {
                                                        ul4Var2 = (ul4) obj5;
                                                        ul4Var2.getClass();
                                                        if (!vv6.m11136v(ul4Var2, za4Var2)) {
                                                            arrayList.add(obj5);
                                                        }
                                                    }
                                                    arrayList2 = new ArrayList();
                                                    size = arrayList.size();
                                                    i = 0;
                                                    while (i < size) {
                                                        obj2 = arrayList.get(i);
                                                        i++;
                                                        gf9 gf9Var4 = gf9Var2;
                                                        if (((ul4) obj2).f35846f != null) {
                                                            arrayList2.add(obj2);
                                                        }
                                                        gf9Var2 = gf9Var4;
                                                    }
                                                    gf9Var = gf9Var2;
                                                    arrayList3 = new ArrayList();
                                                    size2 = arrayList.size();
                                                    i2 = 0;
                                                    while (i2 < size2) {
                                                        obj = arrayList.get(i2);
                                                        i2++;
                                                        ArrayList arrayList5 = arrayList;
                                                        if (((ul4) obj).f35846f == null) {
                                                            arrayList3.add(obj);
                                                        }
                                                        arrayList = arrayList5;
                                                    }
                                                    arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 2), (byte) 16)));
                                                    if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                                        zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                                        jl4Var.f16391l = null;
                                                        jl4Var.f16392m = null;
                                                        jl4Var.f16393n = xf5Var;
                                                        jl4Var.f16394o = z2;
                                                        jl4Var.f16395p = j2;
                                                        jl4Var.f16398s = 3;
                                                        if (m7620l(yk4Var, zl4VarM13000a, jl4Var) == ap1Var) {
                                                            return ap1Var;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            xf5Var2 = xf5Var;
                        } catch (Throwable th) {
                            th = th;
                            xf5Var2 = xf5Var;
                        }
                    } else {
                        if (i4 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xf5Var2 = jl4Var.f16393n;
                        try {
                            yy4.m12769w(obj4);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    obj3 = null;
                    xf5Var2.mo11013g(obj3);
                    throw th;
                }
                long j4 = jl4Var.f16395p;
                boolean z4 = jl4Var.f16394o;
                xf5Var = jl4Var.f16393n;
                String str10 = jl4Var.f16392m;
                za4Var2 = jl4Var.f16391l;
                yy4.m12769w(obj4);
                j2 = j4;
                str2 = str10;
                z2 = z4;
                try {
                    dc9 dc9Var = dc9.f5870a;
                    xf5Var2.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th3) {
                    th = th3;
                    obj3 = null;
                    xf5Var2.mo11013g(obj3);
                    throw th;
                }
            }
            yy4.m12769w(obj4);
            xf5 xf5Var3 = (xf5) this.f24027h;
            jl4Var.f16391l = za4Var;
            str2 = str;
            jl4Var.f16392m = str2;
            jl4Var.f16393n = xf5Var3;
            z2 = z;
            jl4Var.f16394o = z2;
            jl4Var.f16395p = j;
            jl4Var.f16398s = 1;
            if (xf5Var3.mo11012f(jl4Var) == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var3;
            j2 = j;
            za4Var2 = za4Var;
            jl4Var.f16391l = za4Var2;
            jl4Var.f16392m = str2;
            jl4Var.f16393n = xf5Var;
            jl4Var.f16394o = z2;
            jl4Var.f16395p = j2;
            jl4Var.f16398s = 2;
            objM7617h = m7617h(str2, j2, jl4Var);
            if (objM7617h == ap1Var) {
                return ap1Var;
            }
            str3 = str2;
            yk4Var = (yk4) objM7617h;
            if (yk4Var != null) {
                zl4Var = yk4Var.f41991c;
                if (z14.m12812k(gf9Var2.mo240b(), str3)) {
                    list = zl4Var.f43537a;
                    if (z2) {
                        if (list != null) {
                            it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    ul4Var3 = (ul4) it2.next();
                                    ul4Var3.getClass();
                                    if (vv6.m11136v(ul4Var3, za4Var2)) {
                                    }
                                } else {
                                    fm4 fm4Var2 = fm4.f9594j;
                                    String str11 = za4Var2.f43073b;
                                    String str12 = za4Var2.f43072a;
                                    String str13 = za4Var2.f43076e;
                                    String str14 = za4Var2.f43074c;
                                    str4 = za4Var2.f43079h;
                                    if (nl8.m7654p0(str4)) {
                                        str5 = str4;
                                    } else {
                                        str5 = null;
                                    }
                                    arrayList = xb1.m12074y0(list, new ul4(fm4Var2, str11, str12, str13, str14, null, null, str5, null));
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayList.get(i);
                                        i++;
                                        gf9 gf9Var5 = gf9Var2;
                                        if (((ul4) obj2).f35846f != null) {
                                            arrayList2.add(obj2);
                                        }
                                        gf9Var2 = gf9Var5;
                                    }
                                    gf9Var = gf9Var2;
                                    arrayList3 = new ArrayList();
                                    size2 = arrayList.size();
                                    i2 = 0;
                                    while (i2 < size2) {
                                        obj = arrayList.get(i2);
                                        i2++;
                                        ArrayList arrayList6 = arrayList;
                                        if (((ul4) obj).f35846f == null) {
                                            arrayList3.add(obj);
                                        }
                                        arrayList = arrayList6;
                                    }
                                    arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 2), (byte) 16)));
                                    if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                        zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                        jl4Var.f16391l = null;
                                        jl4Var.f16392m = null;
                                        jl4Var.f16393n = xf5Var;
                                        jl4Var.f16394o = z2;
                                        jl4Var.f16395p = j2;
                                        jl4Var.f16398s = 3;
                                        if (m7620l(yk4Var, zl4VarM13000a, jl4Var) == ap1Var) {
                                            return ap1Var;
                                        }
                                    }
                                }
                            }
                        } else {
                            it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    ul4Var3 = (ul4) it2.next();
                                    ul4Var3.getClass();
                                    if (vv6.m11136v(ul4Var3, za4Var2)) {
                                    }
                                } else {
                                    fm4 fm4Var3 = fm4.f9594j;
                                    String str15 = za4Var2.f43073b;
                                    String str16 = za4Var2.f43072a;
                                    String str17 = za4Var2.f43076e;
                                    String str18 = za4Var2.f43074c;
                                    str4 = za4Var2.f43079h;
                                    if (nl8.m7654p0(str4)) {
                                        str5 = str4;
                                    } else {
                                        str5 = null;
                                    }
                                    arrayList = xb1.m12074y0(list, new ul4(fm4Var3, str15, str16, str17, str18, null, null, str5, null));
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayList.get(i);
                                        i++;
                                        gf9 gf9Var6 = gf9Var2;
                                        if (((ul4) obj2).f35846f != null) {
                                            arrayList2.add(obj2);
                                        }
                                        gf9Var2 = gf9Var6;
                                    }
                                    gf9Var = gf9Var2;
                                    arrayList3 = new ArrayList();
                                    size2 = arrayList.size();
                                    i2 = 0;
                                    while (i2 < size2) {
                                        obj = arrayList.get(i2);
                                        i2++;
                                        ArrayList arrayList7 = arrayList;
                                        if (((ul4) obj).f35846f == null) {
                                            arrayList3.add(obj);
                                        }
                                        arrayList = arrayList7;
                                    }
                                    arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 2), (byte) 16)));
                                    if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                        zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                        jl4Var.f16391l = null;
                                        jl4Var.f16392m = null;
                                        jl4Var.f16393n = xf5Var;
                                        jl4Var.f16394o = z2;
                                        jl4Var.f16395p = j2;
                                        jl4Var.f16398s = 3;
                                        if (m7620l(yk4Var, zl4VarM13000a, jl4Var) == ap1Var) {
                                            return ap1Var;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (list != null) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ul4Var = (ul4) it.next();
                                ul4Var.getClass();
                                if (vv6.m11136v(ul4Var, za4Var2)) {
                                    arrayList = new ArrayList();
                                    while (r6.hasNext()) {
                                        ul4Var2 = (ul4) obj5;
                                        ul4Var2.getClass();
                                        if (!vv6.m11136v(ul4Var2, za4Var2)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayList.get(i);
                                        i++;
                                        gf9 gf9Var7 = gf9Var2;
                                        if (((ul4) obj2).f35846f != null) {
                                            arrayList2.add(obj2);
                                        }
                                        gf9Var2 = gf9Var7;
                                    }
                                    gf9Var = gf9Var2;
                                    arrayList3 = new ArrayList();
                                    size2 = arrayList.size();
                                    i2 = 0;
                                    while (i2 < size2) {
                                        obj = arrayList.get(i2);
                                        i2++;
                                        ArrayList arrayList8 = arrayList;
                                        if (((ul4) obj).f35846f == null) {
                                            arrayList3.add(obj);
                                        }
                                        arrayList = arrayList8;
                                    }
                                    arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 2), (byte) 16)));
                                    if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                        zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                        jl4Var.f16391l = null;
                                        jl4Var.f16392m = null;
                                        jl4Var.f16393n = xf5Var;
                                        jl4Var.f16394o = z2;
                                        jl4Var.f16395p = j2;
                                        jl4Var.f16398s = 3;
                                        if (m7620l(yk4Var, zl4VarM13000a, jl4Var) == ap1Var) {
                                            return ap1Var;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ul4Var = (ul4) it.next();
                                ul4Var.getClass();
                                if (vv6.m11136v(ul4Var, za4Var2)) {
                                    arrayList = new ArrayList();
                                    while (r6.hasNext()) {
                                        ul4Var2 = (ul4) obj5;
                                        ul4Var2.getClass();
                                        if (!vv6.m11136v(ul4Var2, za4Var2)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayList.get(i);
                                        i++;
                                        gf9 gf9Var8 = gf9Var2;
                                        if (((ul4) obj2).f35846f != null) {
                                            arrayList2.add(obj2);
                                        }
                                        gf9Var2 = gf9Var8;
                                    }
                                    gf9Var = gf9Var2;
                                    arrayList3 = new ArrayList();
                                    size2 = arrayList.size();
                                    i2 = 0;
                                    while (i2 < size2) {
                                        obj = arrayList.get(i2);
                                        i2++;
                                        ArrayList arrayList9 = arrayList;
                                        if (((ul4) obj).f35846f == null) {
                                            arrayList3.add(obj);
                                        }
                                        arrayList = arrayList9;
                                    }
                                    arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 2), (byte) 16)));
                                    if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                        zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                        jl4Var.f16391l = null;
                                        jl4Var.f16392m = null;
                                        jl4Var.f16393n = xf5Var;
                                        jl4Var.f16394o = z2;
                                        jl4Var.f16395p = j2;
                                        jl4Var.f16398s = 3;
                                        if (m7620l(yk4Var, zl4VarM13000a, jl4Var) == ap1Var) {
                                            return ap1Var;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            xf5Var2 = xf5Var;
            dc9 dc9Var2 = dc9.f5870a;
            xf5Var2.mo11013g(null);
            return dc9Var2;
        } catch (Throwable th4) {
            th = th4;
            xf5Var2 = xf5Var;
            obj3 = null;
            xf5Var2.mo11013g(obj3);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[LOOP:2: B:49:0x00ec->B:124:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[LOOP:3: B:64:0x0144->B:127:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4 A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8 A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2 A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0117  */
    /* JADX WARN: Code duplicated, block: B:57:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0136  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140 A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x014a A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0168 A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0188 A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0197 A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ab A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ba A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01df A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:33:0x00b0, B:35:0x00b4, B:37:0x00c0, B:39:0x00ce, B:41:0x00d6, B:43:0x00dc, B:46:0x00e2, B:54:0x0105, B:58:0x011c, B:74:0x017c, B:76:0x0188, B:78:0x0197, B:80:0x019d, B:82:0x01ab, B:84:0x01ba, B:86:0x01c0, B:88:0x01df, B:90:0x01ed, B:48:0x00e8, B:49:0x00ec, B:51:0x00f2, B:61:0x013a, B:63:0x0140, B:64:0x0144, B:66:0x014a, B:68:0x0159, B:69:0x0162, B:71:0x0168, B:73:0x0178), top: B:106:0x00b0 }] */
    /* JADX INFO: renamed from: q */
    public final Object m7625q(fb4 fb4Var, boolean z, String str, long j, pn1 pn1Var) throws Throwable {
        kl4 kl4Var;
        String str2;
        boolean z2;
        xf5 xf5Var;
        long j2;
        fb4 fb4Var2;
        xf5 xf5Var2;
        Object objM7617h;
        xf5 xf5Var3;
        long j3;
        String str3;
        fb4 fb4Var3;
        yk4 yk4Var;
        zl4 zl4Var;
        List list;
        Iterator it;
        ul4 ul4Var;
        ArrayList arrayList;
        ul4 ul4Var2;
        ArrayList arrayList2;
        int size;
        int i;
        gf9 gf9Var;
        ArrayList arrayList3;
        int size2;
        int i2;
        ArrayList arrayListM12073x0;
        zl4 zl4VarM13000a;
        Object obj;
        Object obj2;
        Iterator it2;
        ul4 ul4Var3;
        String str4;
        String str5;
        Object obj3;
        w73 w73Var = (w73) this.f24023d;
        gf9 gf9Var2 = (gf9) this.f24022c;
        if (pn1Var instanceof kl4) {
            kl4Var = (kl4) pn1Var;
            int i3 = kl4Var.f18246s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kl4Var.f18246s = i3 - Integer.MIN_VALUE;
            } else {
                kl4Var = new kl4(this, pn1Var);
            }
        } else {
            kl4Var = new kl4(this, pn1Var);
        }
        Object obj4 = kl4Var.f18244q;
        int i4 = kl4Var.f18246s;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        j3 = kl4Var.f18243p;
                        boolean z3 = kl4Var.f18242o;
                        xf5Var3 = kl4Var.f18241n;
                        String str6 = kl4Var.f18240m;
                        fb4Var3 = kl4Var.f18239l;
                        try {
                            yy4.m12769w(obj4);
                            str3 = str6;
                            z2 = z3;
                            objM7617h = obj4;
                            ap1Var = ap1Var;
                            try {
                                yk4Var = (yk4) objM7617h;
                                if (yk4Var != null) {
                                    zl4Var = yk4Var.f41991c;
                                    if (z14.m12812k(gf9Var2.mo240b(), str3) && ((Number) w73Var.mo240b()).longValue() == j3 && z14.m12812k(yk4Var.f41989a, str3) && yk4Var.f41990b == j3) {
                                        list = zl4Var.f43537a;
                                        if (z2) {
                                            if (list != null || !list.isEmpty()) {
                                                it2 = list.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        ul4Var3 = (ul4) it2.next();
                                                        ul4Var3.getClass();
                                                        if (e65.m2777H(ul4Var3, fb4Var3)) {
                                                        }
                                                    }
                                                }
                                            }
                                            fm4 fm4Var = fm4.f9595k;
                                            String str7 = fb4Var3.f9151b;
                                            str4 = fb4Var3.f9150a;
                                            String str8 = fb4Var3.f9155f;
                                            String str9 = fb4Var3.f9152c;
                                            if (nl8.m7654p0(str4)) {
                                                str5 = null;
                                            } else {
                                                str5 = str4;
                                            }
                                            arrayList = xb1.m12074y0(list, new ul4(fm4Var, str7, str4, str8, str9, null, null, str5, null));
                                            arrayList2 = new ArrayList();
                                            size = arrayList.size();
                                            i = 0;
                                            while (i < size) {
                                                obj2 = arrayList.get(i);
                                                i++;
                                                gf9 gf9Var3 = gf9Var2;
                                                if (((ul4) obj2).f35846f != null) {
                                                    arrayList2.add(obj2);
                                                }
                                                gf9Var2 = gf9Var3;
                                            }
                                            gf9Var = gf9Var2;
                                            arrayList3 = new ArrayList();
                                            size2 = arrayList.size();
                                            i2 = 0;
                                            while (i2 < size2) {
                                                obj = arrayList.get(i2);
                                                i2++;
                                                ArrayList arrayList4 = arrayList;
                                                if (((ul4) obj).f35846f == null) {
                                                    arrayList3.add(obj);
                                                }
                                                arrayList = arrayList4;
                                            }
                                            arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 3), (byte) 17)));
                                            if (z14.m12812k(gf9Var.mo240b(), str3) && ((Number) w73Var.mo240b()).longValue() == j3) {
                                                zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                                kl4Var.f18239l = null;
                                                kl4Var.f18240m = null;
                                                kl4Var.f18241n = xf5Var3;
                                                kl4Var.f18242o = z2;
                                                kl4Var.f18243p = j3;
                                                kl4Var.f18246s = 3;
                                                if (m7620l(yk4Var, zl4VarM13000a, kl4Var) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                        } else if (list != null || !list.isEmpty()) {
                                            it = list.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    ul4Var = (ul4) it.next();
                                                    ul4Var.getClass();
                                                    if (e65.m2777H(ul4Var, fb4Var3)) {
                                                        arrayList = new ArrayList();
                                                        for (Object obj5 : list) {
                                                            ul4Var2 = (ul4) obj5;
                                                            ul4Var2.getClass();
                                                            if (!e65.m2777H(ul4Var2, fb4Var3)) {
                                                                arrayList.add(obj5);
                                                            }
                                                        }
                                                        arrayList2 = new ArrayList();
                                                        size = arrayList.size();
                                                        i = 0;
                                                        while (i < size) {
                                                            obj2 = arrayList.get(i);
                                                            i++;
                                                            gf9 gf9Var4 = gf9Var2;
                                                            if (((ul4) obj2).f35846f != null) {
                                                                arrayList2.add(obj2);
                                                            }
                                                            gf9Var2 = gf9Var4;
                                                        }
                                                        gf9Var = gf9Var2;
                                                        arrayList3 = new ArrayList();
                                                        size2 = arrayList.size();
                                                        i2 = 0;
                                                        while (i2 < size2) {
                                                            obj = arrayList.get(i2);
                                                            i2++;
                                                            ArrayList arrayList5 = arrayList;
                                                            if (((ul4) obj).f35846f == null) {
                                                                arrayList3.add(obj);
                                                            }
                                                            arrayList = arrayList5;
                                                        }
                                                        arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 3), (byte) 17)));
                                                        if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                                            zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                                            kl4Var.f18239l = null;
                                                            kl4Var.f18240m = null;
                                                            kl4Var.f18241n = xf5Var3;
                                                            kl4Var.f18242o = z2;
                                                            kl4Var.f18243p = j3;
                                                            kl4Var.f18246s = 3;
                                                            if (m7620l(yk4Var, zl4VarM13000a, kl4Var) == ap1Var) {
                                                                return ap1Var;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                xf5Var2 = xf5Var3;
                            } catch (Throwable th) {
                                th = th;
                                xf5Var2 = xf5Var3;
                                obj3 = null;
                                xf5Var2.mo11013g(obj3);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj3 = null;
                            xf5Var2 = xf5Var3;
                        }
                    } else {
                        if (i4 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xf5Var2 = kl4Var.f18241n;
                        try {
                            yy4.m12769w(obj4);
                        } catch (Throwable th3) {
                            th = th3;
                            obj3 = null;
                        }
                    }
                    xf5Var2.mo11013g(obj3);
                    throw th;
                }
                long j4 = kl4Var.f18243p;
                boolean z4 = kl4Var.f18242o;
                xf5Var = kl4Var.f18241n;
                String str10 = kl4Var.f18240m;
                fb4Var2 = kl4Var.f18239l;
                yy4.m12769w(obj4);
                j2 = j4;
                str2 = str10;
                z2 = z4;
                try {
                    dc9 dc9Var = dc9.f5870a;
                    xf5Var2.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th4) {
                    th = th4;
                    obj3 = null;
                    xf5Var2.mo11013g(obj3);
                    throw th;
                }
            }
            yy4.m12769w(obj4);
            xf5 xf5Var4 = (xf5) this.f24027h;
            kl4Var.f18239l = fb4Var;
            str2 = str;
            kl4Var.f18240m = str2;
            kl4Var.f18241n = xf5Var4;
            z2 = z;
            kl4Var.f18242o = z2;
            kl4Var.f18243p = j;
            kl4Var.f18246s = 1;
            if (xf5Var4.mo11012f(kl4Var) == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var4;
            j2 = j;
            fb4Var2 = fb4Var;
            kl4Var.f18239l = fb4Var2;
            kl4Var.f18240m = str2;
            kl4Var.f18241n = xf5Var;
            kl4Var.f18242o = z2;
            kl4Var.f18243p = j2;
            kl4Var.f18246s = 2;
            objM7617h = m7617h(str2, j2, kl4Var);
            if (objM7617h == ap1Var) {
                return ap1Var;
            }
            String str11 = str2;
            xf5Var3 = xf5Var;
            j3 = j2;
            str3 = str11;
            fb4Var3 = fb4Var2;
            yk4Var = (yk4) objM7617h;
            if (yk4Var != null) {
                zl4Var = yk4Var.f41991c;
                if (z14.m12812k(gf9Var2.mo240b(), str3)) {
                    list = zl4Var.f43537a;
                    if (z2) {
                        if (list != null) {
                            it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    ul4Var3 = (ul4) it2.next();
                                    ul4Var3.getClass();
                                    if (e65.m2777H(ul4Var3, fb4Var3)) {
                                    }
                                } else {
                                    fm4 fm4Var2 = fm4.f9595k;
                                    String str12 = fb4Var3.f9151b;
                                    str4 = fb4Var3.f9150a;
                                    String str13 = fb4Var3.f9155f;
                                    String str14 = fb4Var3.f9152c;
                                    if (nl8.m7654p0(str4)) {
                                        str5 = str4;
                                    } else {
                                        str5 = null;
                                    }
                                    arrayList = xb1.m12074y0(list, new ul4(fm4Var2, str12, str4, str13, str14, null, null, str5, null));
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayList.get(i);
                                        i++;
                                        gf9 gf9Var5 = gf9Var2;
                                        if (((ul4) obj2).f35846f != null) {
                                            arrayList2.add(obj2);
                                        }
                                        gf9Var2 = gf9Var5;
                                    }
                                    gf9Var = gf9Var2;
                                    arrayList3 = new ArrayList();
                                    size2 = arrayList.size();
                                    i2 = 0;
                                    while (i2 < size2) {
                                        obj = arrayList.get(i2);
                                        i2++;
                                        ArrayList arrayList6 = arrayList;
                                        if (((ul4) obj).f35846f == null) {
                                            arrayList3.add(obj);
                                        }
                                        arrayList = arrayList6;
                                    }
                                    arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 3), (byte) 17)));
                                    if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                        zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                        kl4Var.f18239l = null;
                                        kl4Var.f18240m = null;
                                        kl4Var.f18241n = xf5Var3;
                                        kl4Var.f18242o = z2;
                                        kl4Var.f18243p = j3;
                                        kl4Var.f18246s = 3;
                                        if (m7620l(yk4Var, zl4VarM13000a, kl4Var) == ap1Var) {
                                            return ap1Var;
                                        }
                                    }
                                }
                            }
                        } else {
                            it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    ul4Var3 = (ul4) it2.next();
                                    ul4Var3.getClass();
                                    if (e65.m2777H(ul4Var3, fb4Var3)) {
                                    }
                                } else {
                                    fm4 fm4Var3 = fm4.f9595k;
                                    String str15 = fb4Var3.f9151b;
                                    str4 = fb4Var3.f9150a;
                                    String str16 = fb4Var3.f9155f;
                                    String str17 = fb4Var3.f9152c;
                                    if (nl8.m7654p0(str4)) {
                                        str5 = str4;
                                    } else {
                                        str5 = null;
                                    }
                                    arrayList = xb1.m12074y0(list, new ul4(fm4Var3, str15, str4, str16, str17, null, null, str5, null));
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayList.get(i);
                                        i++;
                                        gf9 gf9Var6 = gf9Var2;
                                        if (((ul4) obj2).f35846f != null) {
                                            arrayList2.add(obj2);
                                        }
                                        gf9Var2 = gf9Var6;
                                    }
                                    gf9Var = gf9Var2;
                                    arrayList3 = new ArrayList();
                                    size2 = arrayList.size();
                                    i2 = 0;
                                    while (i2 < size2) {
                                        obj = arrayList.get(i2);
                                        i2++;
                                        ArrayList arrayList7 = arrayList;
                                        if (((ul4) obj).f35846f == null) {
                                            arrayList3.add(obj);
                                        }
                                        arrayList = arrayList7;
                                    }
                                    arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 3), (byte) 17)));
                                    if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                        zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                        kl4Var.f18239l = null;
                                        kl4Var.f18240m = null;
                                        kl4Var.f18241n = xf5Var3;
                                        kl4Var.f18242o = z2;
                                        kl4Var.f18243p = j3;
                                        kl4Var.f18246s = 3;
                                        if (m7620l(yk4Var, zl4VarM13000a, kl4Var) == ap1Var) {
                                            return ap1Var;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (list != null) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ul4Var = (ul4) it.next();
                                ul4Var.getClass();
                                if (e65.m2777H(ul4Var, fb4Var3)) {
                                    arrayList = new ArrayList();
                                    while (r6.hasNext()) {
                                        ul4Var2 = (ul4) obj5;
                                        ul4Var2.getClass();
                                        if (!e65.m2777H(ul4Var2, fb4Var3)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayList.get(i);
                                        i++;
                                        gf9 gf9Var7 = gf9Var2;
                                        if (((ul4) obj2).f35846f != null) {
                                            arrayList2.add(obj2);
                                        }
                                        gf9Var2 = gf9Var7;
                                    }
                                    gf9Var = gf9Var2;
                                    arrayList3 = new ArrayList();
                                    size2 = arrayList.size();
                                    i2 = 0;
                                    while (i2 < size2) {
                                        obj = arrayList.get(i2);
                                        i2++;
                                        ArrayList arrayList8 = arrayList;
                                        if (((ul4) obj).f35846f == null) {
                                            arrayList3.add(obj);
                                        }
                                        arrayList = arrayList8;
                                    }
                                    arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 3), (byte) 17)));
                                    if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                        zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                        kl4Var.f18239l = null;
                                        kl4Var.f18240m = null;
                                        kl4Var.f18241n = xf5Var3;
                                        kl4Var.f18242o = z2;
                                        kl4Var.f18243p = j3;
                                        kl4Var.f18246s = 3;
                                        if (m7620l(yk4Var, zl4VarM13000a, kl4Var) == ap1Var) {
                                            return ap1Var;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ul4Var = (ul4) it.next();
                                ul4Var.getClass();
                                if (e65.m2777H(ul4Var, fb4Var3)) {
                                    arrayList = new ArrayList();
                                    while (r6.hasNext()) {
                                        ul4Var2 = (ul4) obj5;
                                        ul4Var2.getClass();
                                        if (!e65.m2777H(ul4Var2, fb4Var3)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayList.get(i);
                                        i++;
                                        gf9 gf9Var8 = gf9Var2;
                                        if (((ul4) obj2).f35846f != null) {
                                            arrayList2.add(obj2);
                                        }
                                        gf9Var2 = gf9Var8;
                                    }
                                    gf9Var = gf9Var2;
                                    arrayList3 = new ArrayList();
                                    size2 = arrayList.size();
                                    i2 = 0;
                                    while (i2 < size2) {
                                        obj = arrayList.get(i2);
                                        i2++;
                                        ArrayList arrayList9 = arrayList;
                                        if (((ul4) obj).f35846f == null) {
                                            arrayList3.add(obj);
                                        }
                                        arrayList = arrayList9;
                                    }
                                    arrayListM12073x0 = xb1.m12073x0(arrayList2, xb1.m12032L0(arrayList3, new j70(new vk4((byte) 3), (byte) 17)));
                                    if (z14.m12812k(gf9Var.mo240b(), str3)) {
                                        zl4VarM13000a = zl4.m13000a(zl4Var, arrayListM12073x0);
                                        kl4Var.f18239l = null;
                                        kl4Var.f18240m = null;
                                        kl4Var.f18241n = xf5Var3;
                                        kl4Var.f18242o = z2;
                                        kl4Var.f18243p = j3;
                                        kl4Var.f18246s = 3;
                                        if (m7620l(yk4Var, zl4VarM13000a, kl4Var) == ap1Var) {
                                            return ap1Var;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            xf5Var2 = xf5Var3;
            dc9 dc9Var2 = dc9.f5870a;
            xf5Var2.mo11013g(null);
            return dc9Var2;
        } catch (Throwable th5) {
            th = th5;
            xf5Var2 = xf5Var;
            obj3 = null;
            xf5Var2.mo11013g(obj3);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ab A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:30:0x00a7, B:32:0x00ab, B:34:0x00b3, B:41:0x00c3, B:42:0x00c7, B:44:0x00cd, B:46:0x00d7, B:48:0x00df, B:49:0x00f0, B:51:0x00f6, B:53:0x0100, B:55:0x0108, B:56:0x0123, B:57:0x0127, B:59:0x0135, B:61:0x0147), top: B:77:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cd A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:30:0x00a7, B:32:0x00ab, B:34:0x00b3, B:41:0x00c3, B:42:0x00c7, B:44:0x00cd, B:46:0x00d7, B:48:0x00df, B:49:0x00f0, B:51:0x00f6, B:53:0x0100, B:55:0x0108, B:56:0x0123, B:57:0x0127, B:59:0x0135, B:61:0x0147), top: B:77:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0163, code lost:
    
        if (m7620l(r1, r4, r2) == r8) goto L63;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7626r(p000.fm4 r21, java.lang.String r22, java.lang.Long r23, java.lang.String r24, long r25, p000.pn1 r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.nl4.m7626r(fm4, java.lang.String, java.lang.Long, java.lang.String, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[LOOP:0: B:58:0x00df->B:112:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009e A[Catch: all -> 0x01bf, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7 A[Catch: all -> 0x01bf, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb A[Catch: all -> 0x01bf, TRY_LEAVE, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db A[Catch: all -> 0x01bf, TRY_ENTER, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5 A[Catch: all -> 0x01bf, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0106 A[Catch: all -> 0x01bf, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0112 A[Catch: all -> 0x01bf, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x011c A[Catch: all -> 0x01bf, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0123  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155 A[Catch: all -> 0x01bf, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0164 A[Catch: all -> 0x01bf, TryCatch #4 {all -> 0x01bf, blocks: (B:30:0x009a, B:32:0x009e, B:34:0x00a6, B:36:0x00aa, B:41:0x00b7, B:43:0x00bb, B:73:0x0137, B:80:0x0175, B:82:0x0183, B:84:0x0195, B:57:0x00db, B:58:0x00df, B:60:0x00e5, B:62:0x00f1, B:63:0x0100, B:65:0x0106, B:67:0x0112, B:69:0x011c, B:71:0x0127, B:72:0x0133, B:74:0x0155, B:75:0x015e, B:77:0x0164, B:79:0x0171), top: B:108:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01af, code lost:
    
        if (m7620l(r1, r4, r2) == r8) goto L86;
     */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7627s(p000.jk4 r26, boolean r27, java.lang.String r28, long r29, p000.pn1 r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.nl4.m7627s(jk4, boolean, java.lang.String, long, pn1):java.lang.Object");
    }

    public nl4(gf9 gf9Var, gf9 gf9Var2, q84 q84Var, fs7 fs7Var, f84 f84Var) {
        this.f24022c = gf9Var;
        this.f24023d = gf9Var2;
        this.f24025f = q84Var;
        this.f24026g = fs7Var;
        this.f24024e = f84Var;
        this.f24027h = new xf5();
    }
}
