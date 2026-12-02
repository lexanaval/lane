package p000;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xj2 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40400i;

    public /* synthetic */ xj2(byte b) {
        this.f40400i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Class<?> returnType;
        byte b = this.f40400i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return new se3(hl8.f12990a, ru4.f31152a, (byte) 1);
            case 1:
                return i15.m4847q(Boolean.FALSE);
            case 2:
                return new h00(hl8.f12990a, (byte) 0);
            case 3:
                return ov6.m8182j(c04.f3512a);
            case 4:
                return EnumC0527o6.Companion.serializer();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new h00(zw2.f44007a, (byte) 0);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new h00(zw2.f44007a, (byte) 0);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Boolean.FALSE;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new b13("font:echo_inter_black", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/font/echo_inter_black.ttf", -1L, -1L)));
            case 9:
                return new b13("font:echo_panchang_extrabold", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/font/echo_panchang_extrabold.otf", -1L, -1L)));
            case 10:
                return new b13("font:echo_panchang_medium", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/font/echo_panchang_medium.otf", -1L, -1L)));
            case 11:
                return new b13("font:lane_benzin_regular", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/font/lane_benzin_regular.ttf", -1L, -1L)));
            case 12:
                return new b13("font:lane_manrope", i15.m4855y(new po7(co2.f4694i, "composeResources/lane.shared.generated.resources/font/lane_manrope.ttf", -1L, -1L)));
            case 13:
            case 14:
            case 15:
            case 16:
                return dc9Var;
            case 17:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 18:
                try {
                    Method method = (Method) m33.f20776k.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 19:
                return new h00(a43.f144a, (byte) 0);
            case 20:
                return i15.m4847q(Boolean.FALSE);
            case 21:
                yl9[] yl9VarArrValues = yl9.values();
                yl9VarArrValues.getClass();
                return new dq2("io.ktor.util.date.WeekDay", yl9VarArrValues);
            case 22:
                xb5[] xb5VarArrValues = xb5.values();
                xb5VarArrValues.getClass();
                return new dq2("io.ktor.util.date.Month", xb5VarArrValues);
            case 23:
                ep3 ep3Var = new ep3((byte) 21);
                ep3Var.m3105S("M4,12.17C5.43,12.17 6.59,13.3 7.47,14.42C7.72,14.73 7.99,15 8.3,15.25C9.43,16.13 10.55,17.29 10.55,18.72C10.55,20.42 9.07,21.8 7.48,21.17C4.78,20.1 2.62,17.94 1.55,15.24C0.92,13.66 2.3,12.17 4,12.17ZM12.2,11.39C12.2,11.84 11.84,12.2 11.39,12.2C10.94,12.2 10.58,11.84 10.58,11.39C10.58,10.94 10.94,10.58 11.39,10.58C11.84,10.58 12.2,10.94 12.2,11.39ZM12.17,4C12.17,2.3 13.66,0.92 15.24,1.55C17.94,2.62 20.1,4.78 21.17,7.48C21.8,9.07 20.42,10.55 18.72,10.55C17.29,10.55 16.13,9.43 15.25,8.3C15,7.99 14.73,7.72 14.42,7.47C13.3,6.59 12.17,5.43 12.17,4Z");
                return ep3.m3082a0(ep3Var);
            case 24:
                return Float.valueOf(1.0f);
            case 25:
                return null;
            case 26:
                return ov6.m8182j(c04.f3512a);
            case 27:
                return new h00(pg3.f27247a, (byte) 0);
            case 28:
                return ti7.Companion.serializer();
            default:
                return new h00(oj3.f25555a, (byte) 0);
        }
    }
}
