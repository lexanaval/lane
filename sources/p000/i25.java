package p000;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i25 extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f13654a = 0;

    /* JADX INFO: renamed from: b */
    public Object f13655b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i25(u55 u55Var, Looper looper) {
        super(looper);
        this.f13655b = u55Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4861a(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        w55 w55Var;
        u55 u55Var;
        i25 i25Var;
        u55 u55Var2;
        switch (this.f13654a) {
            case 0:
                p75 p75Var = (p75) this.f13655b;
                if (p75Var == null) {
                    removeCallbacksAndMessages(null);
                    return;
                }
                b0a b0aVar = p75Var.f26908j;
                Bundle data = message.getData();
                try {
                    switch (message.what) {
                        case 3:
                            Bundle bundleM3526a = fh9.m3526a(data.getBundle("data_options"));
                            ((p75) b0aVar.f1944i).f26913o.m4861a(new f25(b0aVar, new ct7(message.replyTo, (byte) 14), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundleM3526a));
                            break;
                        case 4:
                            ((p75) b0aVar.f1944i).f26913o.m4861a(new e71(b0aVar, new ct7(message.replyTo, (byte) 14), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), (byte) 1));
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            String string = data.getString("data_media_item_id");
                            uq7 uq7Var = (uq7) data.getParcelable("data_result_receiver");
                            ct7 ct7Var = new ct7(message.replyTo, (byte) 14);
                            b0aVar.getClass();
                            if (!TextUtils.isEmpty(string) && uq7Var != null) {
                                ((p75) b0aVar.f1944i).f26913o.m4861a(new g25(b0aVar, ct7Var, string, uq7Var));
                            }
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            Bundle bundleM3526a2 = fh9.m3526a(data.getBundle("data_root_hints"));
                            ((p75) b0aVar.f1944i).f26913o.m4861a(new h25(b0aVar, new ct7(message.replyTo, (byte) 14), data.getInt("data_calling_uid"), data.getString("data_package_name"), data.getInt("data_calling_pid"), bundleM3526a2));
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            ((p75) b0aVar.f1944i).f26913o.m4861a(new a93(b0aVar, new ct7(message.replyTo, (byte) 14), false, (byte) 5));
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            Bundle bundleM3526a3 = fh9.m3526a(data.getBundle("data_search_extras"));
                            String string2 = data.getString("data_search_query");
                            uq7 uq7Var2 = (uq7) data.getParcelable("data_result_receiver");
                            ct7 ct7Var2 = new ct7(message.replyTo, (byte) 14);
                            b0aVar.getClass();
                            if (!TextUtils.isEmpty(string2) && uq7Var2 != null) {
                                ((p75) b0aVar.f1944i).f26913o.m4861a(new g25(b0aVar, ct7Var2, string2, bundleM3526a3, uq7Var2));
                            }
                            break;
                        case 9:
                            Bundle bundleM3526a4 = fh9.m3526a(data.getBundle("data_custom_action_extras"));
                            String string3 = data.getString("data_custom_action");
                            uq7 uq7Var3 = (uq7) data.getParcelable("data_result_receiver");
                            ct7 ct7Var3 = new ct7(message.replyTo, (byte) 14);
                            b0aVar.getClass();
                            if (!TextUtils.isEmpty(string3) && uq7Var3 != null) {
                                ((p75) b0aVar.f1944i).f26913o.m4861a(new f25(b0aVar, ct7Var3, string3, bundleM3526a4, uq7Var3));
                            }
                            break;
                        default:
                            C0863x8.m11952a0("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                            break;
                    }
                    return;
                } catch (RuntimeException e) {
                    C0863x8.m11954b0("MBServiceCompat", "Failed to handle message due to malformed Bundle", e);
                    return;
                }
            case 1:
                if (message.what == 1) {
                    synchronized (((u55) this.f13655b).f35129b) {
                        w55Var = (w55) ((WeakReference) ((u55) this.f13655b).f35131d).get();
                        u55Var = (u55) this.f13655b;
                        i25Var = (i25) u55Var.f35132e;
                        break;
                    }
                    if (w55Var != null) {
                        synchronized (w55Var.f38238d) {
                            u55Var2 = w55Var.f38246l;
                            break;
                        }
                        if (u55Var != u55Var2 || i25Var == null) {
                            return;
                        }
                        w55Var.mo11394c((i75) message.obj);
                        ((u55) this.f13655b).m10617b(w55Var, i25Var);
                        w55Var.mo11394c(null);
                        return;
                    }
                    return;
                }
                return;
            default:
                o55 o55Var = (o55) message.obj;
                oa1 oa1Var = (oa1) this.f13655b;
                if (oa1Var.m7892I(o55Var)) {
                    n55 n55Var = o55Var.f24853e;
                    n55Var.getClass();
                    n55Var.mo2509d();
                    oa1Var.m7899Q(o55Var);
                    return;
                }
                return;
        }
    }

    @Override // android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j) {
        switch (this.f13654a) {
            case 0:
                Bundle data = message.getData();
                ClassLoader classLoader = a25.class.getClassLoader();
                classLoader.getClass();
                data.setClassLoader(classLoader);
                data.putInt("data_calling_uid", Binder.getCallingUid());
                data.putInt("data_calling_pid", Binder.getCallingPid());
                break;
        }
        return super.sendMessageAtTime(message, j);
    }

    public /* synthetic */ i25(Looper looper) {
        super(looper);
    }

    public i25(Looper looper, oa1 oa1Var) {
        super(looper);
        this.f13655b = oa1Var;
    }
}
