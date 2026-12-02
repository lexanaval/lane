package p000;

import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ga */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0236ga implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10750i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f10751j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f10752k;

    public /* synthetic */ C0236ga(Object obj, Object obj2, byte b) {
        this.f10750i = b;
        this.f10751j = obj;
        this.f10752k = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        InputConnection inputConnection;
        long j;
        z = false;
        z = false;
        boolean z = false;
        switch (this.f10750i) {
            case 0:
                return ((C0856x1) this.f10751j).mo37c(((ArrayList) this.f10752k).get(((Number) obj).intValue()));
            case 1:
                int iIntValue = ((Number) obj).intValue();
                return ((C0938z9) this.f10751j).mo5o(Integer.valueOf(iIntValue), ((List) this.f10752k).get(iIntValue));
            case 2:
                int iIntValue2 = ((Number) obj).intValue();
                return ((C0938z9) this.f10751j).mo5o(Integer.valueOf(iIntValue2), ((List) this.f10752k).get(iIntValue2));
            case 3:
                int iIntValue3 = ((Number) obj).intValue();
                return ((C0938z9) this.f10751j).mo5o(Integer.valueOf(iIntValue3), ((List) this.f10752k).get(iIntValue3));
            case 4:
                ez3 ez3Var = (ez3) this.f10751j;
                synchronized (ez3Var.f8614c) {
                    ez3Var.f8616e = true;
                    kf5 kf5Var = ez3Var.f8615d;
                    Object[] objArr = kf5Var.f17776i;
                    int i = kf5Var.f17778k;
                    for (int i2 = 0; i2 < i; i2++) {
                        qo5 qo5Var = (qo5) ((hl9) objArr[i2]).get();
                        if (qo5Var != null && (inputConnection = qo5Var.f29132b) != null) {
                            inputConnection.closeConnection();
                            qo5Var.f29132b = null;
                        }
                    }
                    ez3Var.f8615d.m6253g();
                }
                iw8 iw8Var = ((C0322in) this.f10752k).f14874j;
                iw8Var.f15321b.set(null);
                iw8Var.f15320a.mo3006d();
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0659rq c0659rq = (C0659rq) this.f10751j;
                ChoreographerFrameCallbackC0696sq choreographerFrameCallbackC0696sq = (ChoreographerFrameCallbackC0696sq) this.f10752k;
                synchronized (c0659rq.f30992m) {
                    c0659rq.f30994o.remove(choreographerFrameCallbackC0696sq);
                }
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Choreographer) ((C0733tq) this.f10751j).f34518j).removeFrameCallback((ChoreographerFrameCallbackC0696sq) this.f10752k);
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0099cm) this.f10751j).mo37c(((List) this.f10752k).get(((Number) obj).intValue()));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int iIntValue4 = ((Number) obj).intValue();
                return ((C0938z9) this.f10751j).mo5o(Integer.valueOf(iIntValue4), ((List) this.f10752k).get(iIntValue4));
            case 9:
                int iIntValue5 = ((Number) obj).intValue();
                return ((C0938z9) this.f10751j).mo5o(Integer.valueOf(iIntValue5), ((List) this.f10752k).get(iIntValue5));
            case 10:
                int iIntValue6 = ((Number) obj).intValue();
                return ((C0938z9) this.f10751j).mo5o(Integer.valueOf(iIntValue6), ((List) this.f10752k).get(iIntValue6));
            case 11:
                int iIntValue7 = ((Number) obj).intValue();
                return ((C0938z9) this.f10751j).mo5o(Integer.valueOf(iIntValue7), ((List) this.f10752k).get(iIntValue7));
            case 12:
                int iIntValue8 = ((Number) obj).intValue();
                return ((C0938z9) this.f10751j).mo5o(Integer.valueOf(iIntValue8), ((List) this.f10752k).get(iIntValue8));
            case 13:
                int iIntValue9 = ((Number) obj).intValue();
                return ((C0928z) this.f10751j).mo5o(Integer.valueOf(iIntValue9), ((List) this.f10752k).get(iIntValue9));
            case 14:
                return ((x50) this.f10751j).mo37c(((List) this.f10752k).get(((Number) obj).intValue()));
            case 15:
                return ((x50) this.f10751j).mo37c(((List) this.f10752k).get(((Number) obj).intValue()));
            case 16:
                int iIntValue10 = ((Number) obj).intValue();
                return ((hm0) this.f10751j).mo5o(Integer.valueOf(iIntValue10), ((List) this.f10752k).get(iIntValue10));
            case 17:
                return ((op0) this.f10751j).mo37c(((List) this.f10752k).get(((Number) obj).intValue()));
            case 18:
                ((op0) this.f10751j).mo37c(((List) this.f10752k).get(((Number) obj).intValue()));
                return "owner";
            case 19:
                KeyEvent keyEvent = ((k74) obj).f17392a;
                if (((sj4) this.f10751j).m9868a() == ee3.f7585j && keyEvent.getKeyCode() == 4 && ds7.m2468J(keyEvent) == 1) {
                    ((yu8) this.f10752k).m12724d(null);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 20:
                return ((yf2) this.f10751j).mo37c(((List) this.f10752k).get(((Number) obj).intValue()));
            case 21:
                ((yf2) this.f10751j).mo37c(((List) this.f10752k).get(((Number) obj).intValue()));
                return "echo-track";
            case 22:
                return ((yf2) this.f10751j).mo37c(((ArrayList) this.f10752k).get(((Number) obj).intValue()));
            case 23:
                ((yf2) this.f10751j).mo37c(((ArrayList) this.f10752k).get(((Number) obj).intValue()));
                return "echo-discovery";
            case 24:
                return ((iq2) this.f10751j).mo37c(((List) this.f10752k).get(((Number) obj).intValue()));
            case 25:
                return ((iq2) this.f10751j).mo37c(((List) this.f10752k).get(((Number) obj).intValue()));
            case 26:
                rd8 rd8Var = (rd8) obj;
                synchronized (sd8.f32154c) {
                    j = sd8.f32156e;
                    sd8.f32156e = 1 + j;
                }
                return new cf5(j, rd8Var, (y73) this.f10751j, (y73) this.f10752k);
            case 27:
                int iIntValue11 = ((Number) obj).intValue();
                return ((qh1) this.f10751j).mo5o(Integer.valueOf(iIntValue11), ((List) this.f10752k).get(iIntValue11));
            case 28:
                int iIntValue12 = ((Number) obj).intValue();
                return ((C0239gd) this.f10751j).mo5o(Integer.valueOf(iIntValue12), ((List) this.f10752k).get(iIntValue12));
            default:
                int iIntValue13 = ((Number) obj).intValue();
                return ((tu3) this.f10751j).mo5o(Integer.valueOf(iIntValue13), ((List) this.f10752k).get(iIntValue13));
        }
    }
}
