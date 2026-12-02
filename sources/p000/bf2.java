package p000;

import android.os.Bundle;
import android.util.Log;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bf2 implements ze2, qg1, on1, t98, xp4, yp4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2579i;

    public /* synthetic */ bf2(byte b) {
        this.f2579i = b;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m1136e() {
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: g */
    public static void m1137g(int i) {
        throw new fc9(ov6.m8185m(i, "An unknown field for index "));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m1138h(Object obj, Object obj2) {
        throw new ao8("Fragment " + obj + obj2);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m1139i(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m1140k(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m1141l(String str) throws IOException {
        throw new IOException(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m1142m(String str, Object obj, int i) {
        throw new IllegalArgumentException((str + obj + ((char) i)).toString());
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m1143n(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m1144o(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m1145p(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // p000.ze2
    /* JADX INFO: renamed from: a */
    public final float mo1146a(float f) {
        switch (this.f2579i) {
            case 0:
                return f;
            default:
                return (2.0f - f) * f;
        }
    }

    @Override // p000.yp4
    /* JADX INFO: renamed from: b */
    public final void mo1147b(Object obj, mw2 mw2Var) {
        ((zb6) obj).mo1460c(new yb6(mw2Var));
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        switch (this.f2579i) {
            case 26:
                ((zb6) obj).mo1449A();
                break;
            case 27:
            default:
                ((zb6) obj).mo1468k(0.0f);
                break;
            case 28:
                ((zb6) obj).mo1471n(1);
                break;
        }
    }

    @Override // p000.t98
    /* JADX INFO: renamed from: d */
    public final boolean mo1148d() {
        return false;
    }

    @Override // p000.qg1
    /* JADX INFO: renamed from: f */
    public final Object mo1149f(dc1 dc1Var) {
        switch (this.f2579i) {
            case 2:
                return (ScheduledExecutorService) ExecutorsRegistrar.f4834a.get();
            case 3:
                return (ScheduledExecutorService) ExecutorsRegistrar.f4836c.get();
            case 4:
                return (ScheduledExecutorService) ExecutorsRegistrar.f4835b.get();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                lf4 lf4Var = ExecutorsRegistrar.f4834a;
                return mb9.f21164i;
            default:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(dc1Var);
        }
    }

    @Override // p000.on1
    /* JADX INFO: renamed from: j */
    public final Object mo127j(z3a z3aVar) throws IOException {
        int i;
        Object obj;
        switch (this.f2579i) {
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                i = 403;
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                i = -1;
                break;
            default:
                synchronized (z3aVar.f42805a) {
                    tt4.m10389o("Task is not yet complete", z3aVar.f42807c);
                    if (z3aVar.f42808d) {
                        throw new CancellationException("Task is already canceled.");
                    }
                    boolean zIsInstance = IOException.class.isInstance(z3aVar.f42810f);
                    Exception exc = z3aVar.f42810f;
                    if (zIsInstance) {
                        throw ((Throwable) IOException.class.cast(exc));
                    }
                    if (exc != null) {
                        throw new ju7(exc);
                    }
                    obj = z3aVar.f42809e;
                }
                Bundle bundle = (Bundle) obj;
                if (bundle == null) {
                    m1141l("SERVICE_NOT_AVAILABLE");
                    return null;
                }
                String string = bundle.getString("registration_id");
                if (string != null || (string = bundle.getString("unregistered")) != null) {
                    return string;
                }
                String string2 = bundle.getString("error");
                if ("RST".equals(string2)) {
                    m1141l("INSTANCE_ID_RESET");
                    return null;
                }
                if (string2 != null) {
                    m1141l(string2);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                m1141l("SERVICE_NOT_AVAILABLE");
                return null;
        }
        return Integer.valueOf(i);
    }

    public /* synthetic */ bf2(Object obj, byte b) {
        this.f2579i = b;
    }
}
