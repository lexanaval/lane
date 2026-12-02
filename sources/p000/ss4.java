package p000;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ss4 {

    /* JADX INFO: renamed from: a */
    public static final cb7 f32800a;

    static {
        Object oq7Var;
        try {
            ClassLoader classLoader = nw7.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof cb7) {
                        oq7Var = (cb7) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof m42)) {
                    i++;
                }
                oq7Var = null;
                break;
            }
        } catch (Throwable th) {
            oq7Var = new oq7(th);
        }
        cb7 we2Var = (cb7) (oq7Var instanceof oq7 ? null : oq7Var);
        if (we2Var == null) {
            we2Var = new we2(new xr4((byte) 8), (byte) 1);
        }
        f32800a = we2Var;
    }
}
