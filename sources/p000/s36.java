package p000;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s36 {

    /* JADX INFO: renamed from: a */
    public static s36 f31516a;

    /* JADX INFO: renamed from: a */
    public static s36 m9573a() {
        s36 s36Var = f31516a;
        if (s36Var != null) {
            return s36Var;
        }
        try {
            if ("The Android Project".equalsIgnoreCase(System.getProperty("java.vendor"))) {
                int i = C0212fn.f9617b;
                f31516a = (s36) C0212fn.class.newInstance();
            } else {
                f31516a = (s36) Class.forName("com.google.android.filament.DesktopPlatform").newInstance();
            }
        } catch (Exception unused) {
        }
        s36 s36Var2 = f31516a;
        if (s36Var2 != null) {
            return s36Var2;
        }
        q36 q36Var = new q36();
        f31516a = q36Var;
        return q36Var;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo8639b(Object obj) {
        return obj instanceof Surface;
    }
}
