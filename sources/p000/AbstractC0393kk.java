package p000;

import android.content.Context;
import androidx.test.platform.app.InstrumentationRegistry;
import org.jetbrains.compose.resources.AndroidContextProvider;

/* JADX INFO: renamed from: kk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0393kk {
    /* JADX INFO: renamed from: a */
    public static final void m6322a(int i, k93 k93Var) {
        k93Var.m6067d0(1587247798);
        if (!k93Var.m6053T(i & 1, i != 0)) {
            k93Var.m6056W();
        } else if (((Boolean) k93Var.m6078j(xz3.f41080a)).booleanValue()) {
            k93Var.m6065c0(-1890697985);
            Context context = AndroidContextProvider.f26157i;
            AndroidContextProvider.f26157i = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
            k93Var.m6090p(false);
        } else {
            k93Var.m6065c0(-1890623988);
            k93Var.m6090p(false);
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0938z9(i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Context m6323b() {
        return InstrumentationRegistry.getInstrumentation().getContext();
    }
}
