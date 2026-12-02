package p000;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ab8 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReference f473a = new AtomicReference(null);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public static final ff7 m217a(Context context) {
        ff7 ff7Var;
        ff7 ff7Var2;
        ff7 ff7VarMo1000b;
        AtomicReference atomicReference = f473a;
        Object obj = atomicReference.get();
        ff7 ff7Var3 = obj instanceof ff7 ? (ff7) obj : null;
        if (ff7Var3 != null) {
            return ff7Var3;
        }
        ff7 ff7VarMo1000b2 = null;
        while (true) {
            Object obj2 = atomicReference.get();
            if (obj2 instanceof ff7) {
                ff7Var = (ff7) obj2;
                ff7Var2 = ff7VarMo1000b2;
            } else {
                if (ff7VarMo1000b2 == null) {
                    Context applicationContext = context.getApplicationContext();
                    za8 za8Var = obj2 instanceof za8 ? (za8) obj2 : null;
                    if (za8Var == null || (ff7VarMo1000b = za8Var.mo1000b(applicationContext)) == null) {
                        za8 za8Var2 = applicationContext instanceof za8 ? (za8) applicationContext : null;
                        ff7VarMo1000b2 = za8Var2 != null ? za8Var2.mo1000b(applicationContext) : cb8.f4047a.mo1000b(applicationContext);
                    } else {
                        ff7VarMo1000b2 = ff7VarMo1000b;
                    }
                }
                ff7Var = ff7VarMo1000b2;
                ff7Var2 = ff7Var;
            }
            do {
                if (atomicReference.compareAndSet(obj2, ff7Var)) {
                    ff7Var.getClass();
                    return ff7Var;
                }
            } while (atomicReference.get() == obj2);
            ff7VarMo1000b2 = ff7Var2;
        }
    }
}
