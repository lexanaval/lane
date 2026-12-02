package p000;

import android.view.InputDevice;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m67 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20942i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f20943j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f20944k;

    public /* synthetic */ m67(Object obj, Object obj2, byte b) {
        this.f20942i = b;
        this.f20944k = obj;
        this.f20943j = obj2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f20942i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f20943j;
        Object obj3 = this.f20944k;
        switch (b) {
            case 0:
                return ((h67) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
            case 1:
                return ((yy6) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
            case 2:
                return ((h67) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
            case 3:
                ((h67) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
                return "connection";
            case 4:
                return ((h67) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str = ((ei7) obj2).f7783a;
                str.getClass();
                mi7 mi7Var = ((oi7) obj3).f25506b;
                mi7Var.getClass();
                mi7Var.m7195d(new C0646rd(zBooleanValue, str, (byte) 2));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((oa7) obj3).mo37c(((ArrayList) obj2).get(((Number) obj).intValue()));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                int iIntValue = ((Number) obj).intValue();
                return ((ww7) obj3).mo5o(Integer.valueOf(iIntValue), ((List) obj2).get(iIntValue));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int iIntValue2 = ((Number) obj).intValue();
                return ((ww7) obj3).mo5o(Integer.valueOf(iIntValue2), ((List) obj2).get(iIntValue2));
            case 9:
                int iIntValue3 = ((Number) obj).intValue();
                return ((ww7) obj3).mo5o(Integer.valueOf(iIntValue3), ((ArrayList) obj2).get(iIntValue3));
            case 10:
                KeyEvent keyEvent = ((k74) obj).f17392a;
                kz2 kz2Var = (kz2) obj3;
                InputDevice device = keyEvent.getDevice();
                boolean zM7377h = false;
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEvent.getSource() == 33554433) && ds7.m2468J(keyEvent) == 2 && keyEvent.getSource() != 257)) {
                    if (bz4.m1398l(19, keyEvent)) {
                        zM7377h = ((mz2) kz2Var).m7377h(5, true);
                    } else if (bz4.m1398l(20, keyEvent)) {
                        zM7377h = ((mz2) kz2Var).m7377h(6, true);
                    } else if (bz4.m1398l(21, keyEvent)) {
                        zM7377h = ((mz2) kz2Var).m7377h(3, true);
                    } else if (bz4.m1398l(22, keyEvent)) {
                        zM7377h = ((mz2) kz2Var).m7377h(4, true);
                    } else if (bz4.m1398l(23, keyEvent)) {
                        qe8 qe8Var = ((sj4) obj2).f32449c;
                        if (qe8Var != null) {
                            ((u32) qe8Var).m10601b();
                        }
                        zM7377h = true;
                    }
                }
                return Boolean.valueOf(zM7377h);
            case 11:
                String str2 = (String) obj;
                str2.getClass();
                ((w73) obj3).mo240b();
                ((y73) obj2).mo37c(str2);
                return dc9Var;
            case 12:
                String str3 = (String) obj;
                str3.getClass();
                ((w73) obj3).mo240b();
                k99 k99Var = s29.f31497b;
                ((ef5) obj2).setValue(str3);
                return dc9Var;
            case 13:
                return ((nw8) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
            case 14:
                return ((nw8) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
            case 15:
                ((p79) obj3).f26926a.f37691g.m6256j((C0399kq) obj2);
                return dc9Var;
            case 16:
                return ((z59) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
            case 17:
                return ((z59) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
            case 18:
                ((z59) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
                return "badge";
            case 19:
                return ((gp9) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
            default:
                ((gp9) obj3).mo37c(((List) obj2).get(((Number) obj).intValue()));
                return "wish";
        }
    }
}
