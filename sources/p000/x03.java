package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x03 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f39496a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f39497b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f39498c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f39499d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f39500e;

    public /* synthetic */ x03(String str, Context context, Object obj, int i, byte b) {
        this.f39496a = b;
        this.f39497b = str;
        this.f39498c = context;
        this.f39500e = obj;
        this.f39499d = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.f39496a;
        int i = this.f39499d;
        Object obj = this.f39500e;
        Context context = this.f39498c;
        String str = this.f39497b;
        switch (b) {
            case 0:
                Object[] objArr = {(u03) obj};
                ArrayList arrayList = new ArrayList(1);
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
                return a13.m33b(str, context, Collections.unmodifiableList(arrayList), i);
            default:
                try {
                    return a13.m33b(str, context, (ArrayList) obj, i);
                } catch (Throwable unused) {
                    return new z03(-3);
                }
        }
    }
}
