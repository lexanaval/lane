package p000;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w3a {

    /* JADX INFO: renamed from: a */
    public final int f38088a;

    /* JADX INFO: renamed from: b */
    public final vq8 f38089b = new vq8();

    /* JADX INFO: renamed from: c */
    public final byte f38090c;

    /* JADX INFO: renamed from: d */
    public final Bundle f38091d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ byte f38092e;

    /* JADX WARN: Multi-variable type inference failed */
    public w3a(int i, int i2, Bundle bundle, byte b) {
        this.f38092e = b;
        this.f38088a = i;
        this.f38090c = i2;
        this.f38091d = bundle;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11333a() {
        switch (this.f38092e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11334b(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String strValueOf = String.valueOf(bundle);
            Log.d("MessengerIpcClient", ml1.m7225m(new StringBuilder(string.length() + 16 + strValueOf.length()), "Finishing ", string, " with ", strValueOf));
        }
        this.f38089b.m11094b(bundle);
    }

    /* JADX INFO: renamed from: c */
    public final void m11335c(ri0 ri0Var) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String string2 = ri0Var.toString();
            Log.d("MessengerIpcClient", ml1.m7225m(new StringBuilder(string.length() + 14 + string2.length()), "Failing ", string, " with ", string2));
        }
        this.f38089b.m11093a(ri0Var);
    }

    public final String toString() {
        byte b = this.f38090c;
        int length = String.valueOf((int) b).length();
        int i = this.f38088a;
        int length2 = String.valueOf(i).length();
        boolean zM11333a = m11333a();
        StringBuilder sb = new StringBuilder(length + 19 + length2 + 8 + String.valueOf(zM11333a).length() + 1);
        sb.append("Request { what=");
        sb.append((int) b);
        sb.append(" id=");
        sb.append(i);
        sb.append(" oneWay=");
        sb.append(zM11333a);
        sb.append("}");
        return sb.toString();
    }
}
