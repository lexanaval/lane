package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jo8 extends MenuInflater {

    /* JADX INFO: renamed from: e */
    public static final Class[] f16548e;

    /* JADX INFO: renamed from: f */
    public static final Class[] f16549f;

    /* JADX INFO: renamed from: a */
    public final Object[] f16550a;

    /* JADX INFO: renamed from: b */
    public final Object[] f16551b;

    /* JADX INFO: renamed from: c */
    public final Context f16552c;

    /* JADX INFO: renamed from: d */
    public Object f16553d;

    static {
        Class[] clsArr = {Context.class};
        f16548e = clsArr;
        f16549f = clsArr;
    }

    public jo8(Context context) {
        super(context);
        this.f16552c = context;
        Object[] objArr = {context};
        this.f16550a = objArr;
        this.f16551b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public static Object m5820a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m5820a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX INFO: renamed from: b */
    public final void m5821b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        XmlResourceParser xmlResourceParser2;
        ColorStateList colorStateList;
        int resourceId;
        io8 io8Var = new io8(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = io8Var.f14955a;
            if (eventType != i) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z2 && name2.equals(str)) {
                        xmlResourceParser2 = xmlResourceParser;
                        z2 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            io8Var.f14956b = 0;
                            io8Var.f14957c = 0;
                            io8Var.f14958d = 0;
                            io8Var.f14959e = 0;
                            io8Var.f14960f = true;
                            io8Var.f14961g = true;
                        } else if (name2.equals("item")) {
                            if (!io8Var.f14962h) {
                                io8Var.f14962h = true;
                                io8Var.m5234b(menu2.add(io8Var.f14956b, io8Var.f14963i, io8Var.f14964j, io8Var.f14965k));
                            }
                        } else if (name2.equals("menu")) {
                            xmlResourceParser2 = xmlResourceParser;
                            z = true;
                        }
                        xmlResourceParser2 = xmlResourceParser;
                    }
                } else {
                    xmlResourceParser2 = xmlResourceParser;
                }
            } else if (z2) {
                xmlResourceParser2 = xmlResourceParser;
            } else {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                Context context = this.f16552c;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xd7.f40165l);
                    io8Var.f14956b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    io8Var.f14957c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    io8Var.f14958d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    io8Var.f14959e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    io8Var.f14960f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    io8Var.f14961g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, xd7.f40166m);
                    io8Var.f14963i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                    io8Var.f14964j = (typedArrayObtainStyledAttributes2.getInt(5, io8Var.f14957c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, io8Var.f14958d) & 65535);
                    io8Var.f14965k = typedArrayObtainStyledAttributes2.getText(7);
                    io8Var.f14966l = typedArrayObtainStyledAttributes2.getText(8);
                    io8Var.f14967m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                    String string = typedArrayObtainStyledAttributes2.getString(9);
                    io8Var.f14968n = string == null ? (char) 0 : string.charAt(0);
                    io8Var.f14969o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                    String string2 = typedArrayObtainStyledAttributes2.getString(10);
                    io8Var.f14970p = string2 == null ? (char) 0 : string2.charAt(0);
                    io8Var.f14971q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                    if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                        io8Var.f14972r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                    } else {
                        io8Var.f14972r = io8Var.f14959e;
                    }
                    io8Var.f14973s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                    io8Var.f14974t = typedArrayObtainStyledAttributes2.getBoolean(4, io8Var.f14960f);
                    io8Var.f14975u = typedArrayObtainStyledAttributes2.getBoolean(1, io8Var.f14961g);
                    io8Var.f14976v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                    io8Var.f14979y = typedArrayObtainStyledAttributes2.getString(12);
                    io8Var.f14977w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                    io8Var.f14978x = typedArrayObtainStyledAttributes2.getString(15);
                    String string3 = typedArrayObtainStyledAttributes2.getString(14);
                    boolean z3 = string3 != null;
                    if (z3 && io8Var.f14977w == 0 && io8Var.f14978x == null) {
                        if (io8Var.m5233a(string3, f16549f, this.f16551b) != null) {
                            px7.m8567c();
                            return;
                        }
                    } else if (z3) {
                        Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                    }
                    io8Var.f14980z = typedArrayObtainStyledAttributes2.getText(17);
                    io8Var.f14951A = typedArrayObtainStyledAttributes2.getText(22);
                    if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                        io8Var.f14953C = be2.m1121b(typedArrayObtainStyledAttributes2.getInt(19, -1), io8Var.f14953C);
                    } else {
                        io8Var.f14953C = null;
                    }
                    if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                        if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = r00.m9059K(context, resourceId)) == null) {
                            colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                        }
                        io8Var.f14952B = colorStateList;
                    } else {
                        io8Var.f14952B = null;
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    io8Var.f14962h = false;
                } else if (name3.equals("menu")) {
                    io8Var.f14962h = true;
                    SubMenu subMenuAddSubMenu = menu2.addSubMenu(io8Var.f14956b, io8Var.f14963i, io8Var.f14964j, io8Var.f14965k);
                    io8Var.m5234b(subMenuAddSubMenu.getItem());
                    xmlResourceParser2 = xmlResourceParser;
                    m5821b(xmlResourceParser2, attributeSet, subMenuAddSubMenu);
                } else {
                    xmlResourceParser2 = xmlResourceParser;
                    str = name3;
                    z2 = true;
                }
                xmlResourceParser2 = xmlResourceParser;
            }
            eventType = xmlResourceParser2.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof b95)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.f16552c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                b95 b95Var = (b95) menu;
                if (!b95Var.f2329m) {
                    b95Var.m993s();
                    z = true;
                }
                m5821b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((b95) menu).m992r();
                }
                layout.close();
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (z) {
                ((b95) menu).m992r();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
