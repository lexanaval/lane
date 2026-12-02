package p000;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jk9 extends lk9 {

    /* JADX INFO: renamed from: c */
    public static jk9 f16378c;

    /* JADX INFO: renamed from: d */
    public static final kj7 f16379d = new kj7((byte) 11);

    /* JADX INFO: renamed from: b */
    public final Application f16380b;

    public jk9(Application application) {
        this.f16380b = application;
    }

    @Override // p000.lk9, p000.kk9
    /* JADX INFO: renamed from: a */
    public final gk9 mo5724a(Class cls) {
        Application application = this.f16380b;
        if (application != null) {
            return m5726d(cls, application);
        }
        px7.m8575l("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override // p000.lk9, p000.kk9
    /* JADX INFO: renamed from: b */
    public final gk9 mo5725b(Class cls, yd5 yd5Var) {
        if (this.f16380b != null) {
            return mo5724a(cls);
        }
        Application application = (Application) yd5Var.f18503a.get(f16379d);
        if (application != null) {
            return m5726d(cls, application);
        }
        if (!AbstractC0253gr.class.isAssignableFrom(cls)) {
            return e65.m2795t(cls);
        }
        fr2.m3618q("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final gk9 m5726d(Class cls, Application application) {
        if (!AbstractC0253gr.class.isAssignableFrom(cls)) {
            return e65.m2795t(cls);
        }
        try {
            gk9 gk9Var = (gk9) cls.getConstructor(Application.class).newInstance(application);
            gk9Var.getClass();
            return gk9Var;
        } catch (IllegalAccessException e) {
            b85.m942l("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            b85.m942l("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            b85.m942l("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            b85.m942l("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
