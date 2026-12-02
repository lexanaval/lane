package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q34 extends CancellationException implements un1 {

    /* JADX INFO: renamed from: i */
    public final transient b44 f28305i;

    public q34(String str, Throwable th, b44 b44Var) {
        super(str);
        this.f28305i = b44Var;
        if (th != null) {
            initCause(th);
        }
    }

    @Override // p000.un1
    /* JADX INFO: renamed from: a */
    public final Throwable mo7678a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q34)) {
            return false;
        }
        q34 q34Var = (q34) obj;
        if (!z14.m12812k(q34Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = q34Var.f28305i;
        if (obj2 == null) {
            obj2 = om5.f25906j;
        }
        Object obj3 = this.f28305i;
        if (obj3 == null) {
            obj3 = om5.f25906j;
        }
        return z14.m12812k(obj2, obj3) && z14.m12812k(q34Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        Object obj = this.f28305i;
        if (obj == null) {
            obj = om5.f25906j;
        }
        int iHashCode2 = (obj.hashCode() + iHashCode) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.f28305i;
        if (obj == null) {
            obj = om5.f25906j;
        }
        sb.append(obj);
        return sb.toString();
    }
}
