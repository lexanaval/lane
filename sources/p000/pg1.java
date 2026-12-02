package p000;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pg1 implements gb7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f27242a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27243b;

    public /* synthetic */ pg1(Object obj, byte b) {
        this.f27242a = b;
        this.f27243b = obj;
    }

    @Override // p000.gb7
    public final Object get() {
        byte b = this.f27242a;
        Object obj = this.f27243b;
        switch (b) {
            case 0:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new l24("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " was not found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new l24(ml1.m7224l("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new l24(ml1.m7224l("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new l24(wv8.m11686e("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new l24(wv8.m11686e("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) obj;
            default:
                return new nq3((iv2) obj);
        }
    }
}
