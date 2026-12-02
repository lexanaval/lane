package p000;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ul9 {

    /* JADX INFO: renamed from: a */
    public static final wl9 f35870a;

    static {
        wl9 ko3Var;
        try {
            ko3Var = new b0a((WebViewProviderFactoryBoundaryInterface) hz0.m4774f0(WebViewProviderFactoryBoundaryInterface.class, fy4.m3736X()));
        } catch (ClassNotFoundException unused) {
            ko3Var = new ko3((byte) 12);
        } catch (IllegalAccessException e) {
            e = e;
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e2) {
            e = e2;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw new RuntimeException(e);
        }
        f35870a = ko3Var;
    }
}
