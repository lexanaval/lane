package p000;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v95 {

    /* JADX INFO: renamed from: a */
    public static final char[] f36798a;

    static {
        char[] cArr = new char[80];
        f36798a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m10979a(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f36798a, 0, i2);
            i -= i2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m10980b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m10980b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m10980b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m10979a(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            i41 i41Var = i41.f13703k;
            sb.append(y95.m12547z(new i41(((String) obj).getBytes(i14.f13605a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof i41) {
            sb.append(": \"");
            sb.append(y95.m12547z((i41) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof t93) {
            sb.append(" {");
            m10981c((t93) obj, sb, i + 2);
            sb.append("\n");
            m10979a(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i3 = i + 2;
        m10980b(sb, i3, "key", entry.getKey());
        m10980b(sb, i3, "value", entry.getValue());
        sb.append("\n");
        m10979a(i, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:95:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ef  */
    /* JADX INFO: renamed from: c */
    public static void m10981c(t93 t93Var, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = t93Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    m10980b(sb, i, strSubstring.substring(0, strSubstring.length() - 4), t93.m10119e(method2, t93Var, new Object[0]));
                }
                i2 = i3;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m10980b(sb, i, strSubstring.substring(0, strSubstring.length() - 3), t93.m10119e(method, t93Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM10119e = t93.m10119e(method4, t93Var, new Object[0]);
                    if (method5 == null) {
                        zBooleanValue = true;
                        if (objM10119e instanceof Boolean) {
                            zEquals = !((Boolean) objM10119e).booleanValue();
                        } else if (objM10119e instanceof Integer) {
                            if (((Integer) objM10119e).intValue() == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM10119e instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM10119e).floatValue()) == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM10119e instanceof Double) {
                            if (Double.doubleToRawLongBits(((Double) objM10119e).doubleValue()) == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM10119e instanceof String) {
                            zEquals = objM10119e.equals("");
                        } else if (objM10119e instanceof i41) {
                            zEquals = objM10119e.equals(i41.f13703k);
                        } else if (!(objM10119e instanceof AbstractC0190f1) ? !((objM10119e instanceof Enum) && ((Enum) objM10119e).ordinal() == 0) : objM10119e != ((t93) ((t93) ((AbstractC0190f1) objM10119e)).mo6406c(6))) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        }
                    } else {
                        zBooleanValue = ((Boolean) t93.m10119e(method5, t93Var, new Object[0])).booleanValue();
                    }
                    if (zBooleanValue) {
                        m10980b(sb, i, strSubstring, objM10119e);
                    }
                }
            }
            i2 = i3;
        }
        gc9 gc9Var = t93Var.unknownFields;
        if (gc9Var != null) {
            for (int i5 = 0; i5 < gc9Var.f10874a; i5++) {
                m10980b(sb, i, String.valueOf(gc9Var.f10875b[i5] >>> 3), gc9Var.f10876c[i5]);
            }
        }
    }
}
