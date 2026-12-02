package p000;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rw4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31241i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f31242j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f31243k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f31244l;

    public /* synthetic */ rw4(ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, byte b) {
        this.f31241i = b;
        this.f31242j = ef5Var;
        this.f31243k = ef5Var2;
        this.f31244l = ef5Var3;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Map mapSingletonMap;
        byte b = this.f31241i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f31244l;
        ef5 ef5Var2 = this.f31243k;
        ef5 ef5Var3 = this.f31242j;
        switch (b) {
            case 0:
                sk4 sk4Var = (sk4) obj;
                sk4Var.getClass();
                ef5Var3.setValue(null);
                ef5Var2.setValue(sk4Var);
                ef5Var.setValue(Boolean.TRUE);
                break;
            case 1:
                w73 w73Var = (w73) obj;
                w73Var.getClass();
                if (((sk4) ef5Var3.getValue()) != null && ((Boolean) ef5Var2.getValue()).booleanValue()) {
                    ef5Var.setValue(w73Var);
                    ef5Var2.setValue(Boolean.FALSE);
                }
                break;
            default:
                String str = (String) obj;
                str.getClass();
                if (!((Boolean) ef5Var3.getValue()).booleanValue()) {
                    Map map = (Map) ef5Var2.getValue();
                    Boolean bool = (Boolean) ((Map) ef5Var2.getValue()).get(str);
                    Boolean boolValueOf = Boolean.valueOf(!(bool != null ? bool.booleanValue() : false));
                    map.getClass();
                    if (map.isEmpty()) {
                        mapSingletonMap = Collections.singletonMap(str, boolValueOf);
                        mapSingletonMap.getClass();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                        linkedHashMap.put(str, boolValueOf);
                        mapSingletonMap = linkedHashMap;
                    }
                    ef5Var2.setValue(mapSingletonMap);
                    ef5Var.setValue(null);
                }
                break;
        }
        return dc9Var;
    }
}
