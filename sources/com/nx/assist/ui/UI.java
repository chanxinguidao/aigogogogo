package com.nx.assist.ui;

import I1I.IL1Iii;
import I1I.Ilil.ILil.lLi1LL;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import com.google.android.flexbox.BuildConfig;
import com.google.gson.Gson;
import com.nx.assist.UIMgr;
import com.nx.baseui.X5WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class UI implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, RadioGroup.OnCheckedChangeListener, AdapterView.OnItemSelectedListener {
    private int mHandle;
    private int mIndex;
    private UI mParent;
    private String mTag;
    private Map<String, Map<String, String>> mValuesRead;
    private View mView;
    private UI mWindow;
    private List<UI> mChilds = new ArrayList();
    private Map<String, String> attrib = new HashMap();
    private Map<String, Map<String, String>> mValues = new HashMap();
    private boolean isUserClicked = false;

    public UI(XmlPullParser xmlPullParser, int i) {
        this.mValuesRead = new HashMap();
        this.mHandle = -1;
        this.mIndex = -1;
        this.mTag = xmlPullParser.getName();
        this.mHandle = i;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            this.attrib.put(xmlPullParser.getAttributeName(i2), xmlPullParser.getAttributeValue(i2));
        }
        if (TextUtils.isEmpty(this.mTag) || this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{51, 91, 86, 84, 90, 79}, IL1Iii.IL1Iii(new byte[]{1, 2, 92, 8, 86, 12}, IL1Iii.IL1Iii(new byte[]{0, 9, 83, 8, 83, 80}, "e9700d")))) != 0) {
            return;
        }
        this.mIndex = 0;
        this.mValuesRead = UIMgr.getInstance().loadUIConfig(getAttribString(IL1Iii.IL1Iii(new byte[]{87, 13, 88, 86, 90, 84}, IL1Iii.IL1Iii(new byte[]{0, 84, 7, 7, 10, 11}, IL1Iii.IL1Iii(new byte[]{3, 1, 5, 15, 8, 94}, "77481f")))));
    }

    private int getAlign(String str) {
        if (TextUtils.isEmpty(str)) {
            return 19;
        }
        int i = 0;
        for (String str2 : str.split(IL1Iii.IL1Iii(new byte[]{105, 29}, IL1Iii.IL1Iii(new byte[]{0, 5, 81, 9, 84, 85}, IL1Iii.IL1Iii(new byte[]{1, 93, 7, 8, 9, 83}, "49b18d"))))) {
            if (str2.equals(IL1Iii.IL1Iii(new byte[]{87, 0, 87, 18, 84, 23}, IL1Iii.IL1Iii(new byte[]{13, 84, 8, 95, 5, 82}, IL1Iii.IL1Iii(new byte[]{91, 3, 85, 92, 3, 86}, "b2de7a"))))) {
                i = 17;
            } else if (str2.equals(IL1Iii.IL1Iii(new byte[]{1, 80, 87, 76, 86, 22, 61, 67, 92, 74, 71, 13, 1, 84, 85}, IL1Iii.IL1Iii(new byte[]{82, 12, 1, 15, 80, 85}, IL1Iii.IL1Iii(new byte[]{0, 91, 94, 2, 0, 82}, "0bf5cc"))))) {
                i |= 16;
            } else if (str2.equals(IL1Iii.IL1Iii(new byte[]{84, 85, 10, 70, 85, 70, 104, 88, 11, 64, 89, 78, 88, 94, 16, 83, 92}, IL1Iii.IL1Iii(new byte[]{85, 6, 87, 3, 9, 1}, IL1Iii.IL1Iii(new byte[]{4, 15, 82, 80, 90, 7}, "f9aac2"))))) {
                i |= 1;
            } else if (str2.equals(IL1Iii.IL1Iii(new byte[]{93, 0, 81, 23}, IL1Iii.IL1Iii(new byte[]{85, 0, 5, 84, 80, 84}, IL1Iii.IL1Iii(new byte[]{86, 7, 10, 82, 6, 81}, "2b8ed0"))))) {
                i |= 3;
            } else if (str2.equals(IL1Iii.IL1Iii(new byte[]{67, 94, 67}, IL1Iii.IL1Iii(new byte[]{81, 0, 81, 11, 0, 11}, IL1Iii.IL1Iii(new byte[]{81, 84, 6, 0, 93, 94}, "7ed88f"))))) {
                i |= 48;
            } else if (str2.equals(IL1Iii.IL1Iii(new byte[]{22, 94, 83, 13, 65}, IL1Iii.IL1Iii(new byte[]{93, 86, 85, 92, 84, 0}, IL1Iii.IL1Iii(new byte[]{91, 84, 3, 14, 81, 7}, "b5b70e"))))) {
                i |= 5;
            } else if (str2.equals(IL1Iii.IL1Iii(new byte[]{84, 93, 23, 16, 88, 95}, IL1Iii.IL1Iii(new byte[]{83, 5, 82, 85, 3, 3}, IL1Iii.IL1Iii(new byte[]{4, 4, 84, 80, 81, 9}, "a3eae8"))))) {
                i |= 80;
            }
        }
        return i;
    }

    private Rect getRect(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Rect rect = new Rect();
        String[] strArrSplit = str.split(IL1Iii.IL1Iii(new byte[]{29}, IL1Iii.IL1Iii(new byte[]{5, 15, 0, 1, 80, 88}, IL1Iii.IL1Iii(new byte[]{6, 1, 82, 6, 85, 93}, "26e5dd"))));
        if (strArrSplit.length != 4) {
            return rect;
        }
        int[] iArr = new int[4];
        for (int i = 0; i < 4; i++) {
            try {
                iArr[i] = Integer.parseInt(strArrSplit[i]);
            } catch (Exception unused) {
            }
        }
        rect.left = iArr[0];
        rect.top = iArr[1];
        rect.right = iArr[2];
        rect.bottom = iArr[3];
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0adb  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x1200  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x1274 A[LOOP:0: B:343:0x126c->B:345:0x1274, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View inflateViewImp(android.content.Context r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 6531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nx.assist.ui.UI.inflateViewImp(android.content.Context):android.view.View");
    }

    private void layoutView(View view) {
        try {
            int attribInt = getAttribInt(IL1Iii.IL1Iii(new byte[]{66, 88, 9, 64, 69, 76, 65, 85}, IL1Iii.IL1Iii(new byte[]{3, 0, 80, 6, 80, 4}, IL1Iii.IL1Iii(new byte[]{3, 86, 5, 84, 0, 6}, "1f3ea7"))), 0);
            if (attribInt == 0 || attribInt == 4 || attribInt == 8) {
                view.setVisibility(attribInt);
            }
        } catch (Exception unused) {
        }
    }

    private void setMargin(LinearLayout.LayoutParams layoutParams) {
        Rect rect;
        String attribString = getAttribString(IL1Iii.IL1Iii(new byte[]{11, 2, 74, 95, 8, 93}, IL1Iii.IL1Iii(new byte[]{95, 7, 93, 94, 0, 5}, IL1Iii.IL1Iii(new byte[]{14, 0, 7, 82, 7, 87}, "7db4fa"))));
        if (!TextUtils.isEmpty(attribString) && (rect = getRect(attribString)) != null) {
            layoutParams.setMargins(rect.left, rect.top, rect.right, rect.bottom);
        }
        boolean z = false;
        UI parent = getParent();
        if (parent != null && (parent.getTag().equals(IL1Iii.IL1Iii(new byte[]{102, 5, 1, 6}, IL1Iii.IL1Iii(new byte[]{2, 87, 81, 87, 5, 13}, IL1Iii.IL1Iii(new byte[]{82, 3, 84, 81, 93, 85}, "f0ce9a")))) || parent.getAttribInt(IL1Iii.IL1Iii(new byte[]{86, 74, 13, 83, 15, 69, 88, 76, 13, 89, 15}, IL1Iii.IL1Iii(new byte[]{11, 12, 87, 82, 2, 84}, IL1Iii.IL1Iii(new byte[]{1, 80, 2, 84, 80, 86}, "3d1033"))), 1) != 0)) {
            z = true;
        }
        int i = layoutParams.width;
        int i2 = layoutParams.height;
        if (z) {
            if (i2 == -1) {
                layoutParams.weight = 1.0f;
            }
        } else if (i == -1) {
            layoutParams.weight = 1.0f;
        }
    }

    private void setPadding() {
        Rect rect;
        String attribString = getAttribString(IL1Iii.IL1Iii(new byte[]{70, 87, 86, 86, 94, 95, 81}, IL1Iii.IL1Iii(new byte[]{7, 87, 81, 7, 4, 2}, IL1Iii.IL1Iii(new byte[]{6, 5, 81, 13, 82, 6}, "7d28a5"))));
        if (TextUtils.isEmpty(attribString) || (rect = getRect(attribString)) == null) {
            return;
        }
        this.mView.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public boolean addChild(UI ui) {
        if (ui == null) {
            return false;
        }
        ui.setParent(this);
        String tag = ui.getTag();
        if (this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{49, 13, 10, 81, 13, 22}, IL1Iii.IL1Iii(new byte[]{5, 87, 84, 83, 7, 84}, IL1Iii.IL1Iii(new byte[]{86, 86, 4, 0, 87, 81}, "5e4f2d")))) != 0 && this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{98, 83, 80, 86}, IL1Iii.IL1Iii(new byte[]{80, 2, 3, 85, 0, 2}, IL1Iii.IL1Iii(new byte[]{84, 8, 82, 0, 86, 0}, "68ff2d")))) != 0) {
            ui.setIndex(this.mIndex);
        }
        if (this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{101, 93, 93, 81, 92, 17}, IL1Iii.IL1Iii(new byte[]{83, 3, 87, 86, 87, 81}, IL1Iii.IL1Iii(new byte[]{84, 1, 84, 5, 7, 81}, "560fcf")))) == 0) {
            if (tag.compareTo(IL1Iii.IL1Iii(new byte[]{49, 84, 81, 4}, IL1Iii.IL1Iii(new byte[]{5, 4, 80, 82, 84, 2}, IL1Iii.IL1Iii(new byte[]{0, 85, 4, 7, 3, 80}, "ddb4fb")))) != 0) {
                return false;
            }
            ui.setIndex(this.mIndex);
            this.mIndex++;
            this.mChilds.add(ui);
            return true;
        }
        if (this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{103, 83, 86, 0}, IL1Iii.IL1Iii(new byte[]{84, 2, 83, 1, 82, 80}, IL1Iii.IL1Iii(new byte[]{81, 2, 3, 85, 7, 0}, "22a1e1")))) == 0 || this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{124, 10, 12, 93, 82, 75, 124, 2, 27, 87, 70, 77}, IL1Iii.IL1Iii(new byte[]{83, 5, 80, 11, 87, 8}, IL1Iii.IL1Iii(new byte[]{87, 94, 2, 87, 84, 80}, "480d0a")))) == 0) {
            if (tag.compareTo(IL1Iii.IL1Iii(new byte[]{99, 85, 82, 0}, IL1Iii.IL1Iii(new byte[]{11, 0, 86, 4, 81, 11}, IL1Iii.IL1Iii(new byte[]{11, 13, 82, 86, 2, 13}, "391765")))) == 0 || tag.compareTo(IL1Iii.IL1Iii(new byte[]{97, 94, 92, 80, 14, 18}, IL1Iii.IL1Iii(new byte[]{85, 84, 0, 5, 80, 93}, IL1Iii.IL1Iii(new byte[]{1, 5, 11, 0, 87, 8}, "bf91f0")))) == 0) {
                return false;
            }
            if (this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{52, 0, 87, 7}, IL1Iii.IL1Iii(new byte[]{80, 89, 5, 82, 7, 5}, IL1Iii.IL1Iii(new byte[]{85, 12, 1, 1, 80, 5}, "a4414f")))) == 0) {
                ui.setIndex(this.mIndex);
            }
            this.mChilds.add(ui);
            return true;
        }
        if ((this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{119, 89, 14, 6, 10, 116, 91, 78}, IL1Iii.IL1Iii(new byte[]{6, 15, 91, 80, 0, 87}, IL1Iii.IL1Iii(new byte[]{6, 8, 9, 6, 0, 4}, "4112ee")))) != 0 && this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{114, 95, 82, 83, 93, 114, 94, 79, 112, 66, 89, 69, 65}, IL1Iii.IL1Iii(new byte[]{80, 15, 81, 2, 6, 4}, IL1Iii.IL1Iii(new byte[]{5, 90, 3, 10, 82, 2}, "dbe8b6")))) != 0 && this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{99, 87, 81, 88, 93, 126, 67, 89, 64, 65}, IL1Iii.IL1Iii(new byte[]{1, 0, 5, 1, 4, 1}, IL1Iii.IL1Iii(new byte[]{86, 15, 7, 2, 6, 94}, "f9720f")))) != 0) || tag.compareTo(IL1Iii.IL1Iii(new byte[]{126, 66, 77, 13, 90, 86}, IL1Iii.IL1Iii(new byte[]{4, 84, 93, 82, 80, 8}, IL1Iii.IL1Iii(new byte[]{12, 5, 2, 83, 92, 0}, "9cfe90")))) != 0) {
            return false;
        }
        this.mChilds.add(ui);
        return true;
    }

    public String checkResult() {
        if (this.mTag.equals(IL1Iii.IL1Iii(new byte[]{49, 86, 78, 17, 48, 13, 0, 68}, IL1Iii.IL1Iii(new byte[]{83, 1, 82, 93, 84, 92}, IL1Iii.IL1Iii(new byte[]{3, 6, 7, 89, 4, 15}, "54ca67")))) || this.mTag.equals(IL1Iii.IL1Iii(new byte[]{123, 22, 70, 76, 11, 92}, IL1Iii.IL1Iii(new byte[]{0, 7, 80, 12, 6, 3}, IL1Iii.IL1Iii(new byte[]{8, 7, 80, 7, 7, 8}, "1c23e9")))) || this.mTag.equals(IL1Iii.IL1Iii(new byte[]{35, 1, 88, 77, 48, 87, 30, 17}, IL1Iii.IL1Iii(new byte[]{4, 0, 0, 13, 92, 1}, IL1Iii.IL1Iii(new byte[]{81, 93, 8, 12, 92, 6}, "3898d5"))))) {
            View view = this.mView;
            if (view != null && (view instanceof TextView)) {
                this.mWindow.setValue(this.mIndex, getAttribString(IL1Iii.IL1Iii(new byte[]{88, 2}, IL1Iii.IL1Iii(new byte[]{80, 83, 8, 90, 0, 87}, IL1Iii.IL1Iii(new byte[]{2, 84, 10, 15, 2, 4}, "ca273b")))), ((TextView) view).getText().toString());
            }
            return null;
        }
        if (this.mTag.equals(IL1Iii.IL1Iii(new byte[]{33, 14, 83, 1, 88, 38, 13, 30}, IL1Iii.IL1Iii(new byte[]{0, 84, 4, 86, 10, 86}, IL1Iii.IL1Iii(new byte[]{87, 80, 1, 1, 92, 4}, "5b35e6"))))) {
            View view2 = this.mView;
            if (view2 != null && (view2 instanceof CheckBox)) {
                this.mWindow.setValue(this.mIndex, getAttribString(IL1Iii.IL1Iii(new byte[]{81, 84}, IL1Iii.IL1Iii(new byte[]{10, 6, 82, 2, 1, 90}, IL1Iii.IL1Iii(new byte[]{83, 6, 4, 81, 8, 85}, "a02f17")))), Boolean.toString(((CheckBox) view2).isChecked()));
            }
            return null;
        }
        if (!this.mTag.equals(IL1Iii.IL1Iii(new byte[]{33, 94, 94, 4, 95, 39, 13, 73}, IL1Iii.IL1Iii(new byte[]{85, 4, 11, 3, 84, 82}, IL1Iii.IL1Iii(new byte[]{7, 6, 0, 82, 93, 7}, "038790")))) && !this.mTag.equals(IL1Iii.IL1Iii(new byte[]{55, 80, 1, 94, 14, 113, 23, 94, 16, 71}, IL1Iii.IL1Iii(new byte[]{93, 5, 85, 7, 84, 2}, IL1Iii.IL1Iii(new byte[]{89, 3, 5, 0, 1, 3}, "a75047"))))) {
            if (this.mChilds != null) {
                for (int i = 0; i < this.mChilds.size(); i++) {
                    this.mChilds.get(i).checkResult();
                }
            }
            if (this.mTag.compareTo(IL1Iii.IL1Iii(new byte[]{100, 10, 8, 92, 91, 64}, IL1Iii.IL1Iii(new byte[]{10, 5, 4, 90, 13, 4}, IL1Iii.IL1Iii(new byte[]{1, 86, 84, 81, 15, 80}, "80636c")))) == 0) {
                try {
                    return new Gson().toJson(this.mValues);
                } catch (Exception e) {
                    Log.i(IL1Iii.IL1Iii(new byte[]{42, 108}, IL1Iii.IL1Iii(new byte[]{83, 87, 3, 91, 81, 87}, IL1Iii.IL1Iii(new byte[]{6, 81, 5, 12, 85, 83}, "12d577"))), e.toString());
                }
            }
            return null;
        }
        View view3 = this.mView;
        if (view3 != null && (view3 instanceof RadioGroup)) {
            this.mWindow.setValue(this.mIndex, getAttribString(IL1Iii.IL1Iii(new byte[]{94, 1}, IL1Iii.IL1Iii(new byte[]{81, 7, 10, 10, 90, 90}, IL1Iii.IL1Iii(new byte[]{85, 6, 0, 4, 3, 14}, "3d36a7")))), Integer.toString(((RadioGroup) view3).getCheckedRadioButtonId()));
        }
        View view4 = this.mView;
        if (view4 != null && (view4 instanceof Spinner)) {
            this.mWindow.setValue(this.mIndex, getAttribString(IL1Iii.IL1Iii(new byte[]{11, 6}, IL1Iii.IL1Iii(new byte[]{90, 0, 7, 2, 84, 7}, IL1Iii.IL1Iii(new byte[]{14, 82, 4, 2, 83, 0}, "60f70c")))), Integer.toString(((Spinner) view4).getSelectedItemPosition()));
        }
        return null;
    }

    public boolean getAttribBoolean(String str, boolean z) {
        try {
            String str2 = this.attrib.get(str);
            return !TextUtils.isEmpty(str2) ? Boolean.parseBoolean(str2) : z;
        } catch (Exception unused) {
            return z;
        }
    }

    public int getAttribInt(String str, int i) {
        try {
            String str2 = this.attrib.get(str);
            return !TextUtils.isEmpty(str2) ? Integer.parseInt(str2) : i;
        } catch (Exception unused) {
            return i;
        }
    }

    public String getAttribString(String str) {
        return this.attrib.get(str);
    }

    public int getHandle() {
        return this.mHandle;
    }

    public UI getParent() {
        return this.mParent;
    }

    public String getTag() {
        return this.mTag;
    }

    public String getUIValue(String str, int i, String str2) {
        CharSequence text;
        if (this.mIndex == i) {
            String attribString = getAttribString(IL1Iii.IL1Iii(new byte[]{88, 87}, IL1Iii.IL1Iii(new byte[]{8, 2, 84, 0, 0, 80}, IL1Iii.IL1Iii(new byte[]{12, 8, 87, 92, 4, 1}, "59fd1e"))));
            if (str != null && attribString != null && str2 != null && str2.compareTo(attribString) == 0) {
                if (str.equals(IL1Iii.IL1Iii(new byte[]{85, 81, 65, 66, 11, 64, 87, 76, 65, 84, 13, 88, 93, 70}, IL1Iii.IL1Iii(new byte[]{81, 81, 0, 5, 6, 13}, IL1Iii.IL1Iii(new byte[]{6, 84, 13, 2, 83, 13}, "e18074"))))) {
                    View view = this.mView;
                    if (view != null && (view instanceof TextView)) {
                        return Integer.toHexString(((TextView) view).getCurrentTextColor());
                    }
                } else if (str.equals(IL1Iii.IL1Iii(new byte[]{5, 4, 71, 77, 12, 82, 12, 0, 81, 84, 0}, IL1Iii.IL1Iii(new byte[]{0, 85, 86, 0, 84, 83}, IL1Iii.IL1Iii(new byte[]{4, 2, 92, 15, 87, 83}, "f697f7"))))) {
                    View view2 = this.mView;
                    if (view2 != null) {
                        return Boolean.toString(view2.isEnabled());
                    }
                } else if (str.equals(IL1Iii.IL1Iii(new byte[]{5, 92, 66, 69, 13, 71, 11, 74, 95, 82, 8, 84}, IL1Iii.IL1Iii(new byte[]{82, 1, 2, 83, 87, 87}, IL1Iii.IL1Iii(new byte[]{7, 15, 5, 85, 87, 80}, "7716d6"))))) {
                    View view3 = this.mView;
                    if (view3 != null) {
                        return Integer.toString(view3.getVisibility());
                    }
                } else if (str.equals(IL1Iii.IL1Iii(new byte[]{85, 4, 22, 67, 91, 66, 87, 25, 22}, IL1Iii.IL1Iii(new byte[]{1, 7, 83, 85, 11, 2}, IL1Iii.IL1Iii(new byte[]{5, 84, 85, 90, 91, 2}, "62d9b6"))))) {
                    View view4 = this.mView;
                    if (view4 != null && (view4 instanceof TextView)) {
                        return ((TextView) view4).getText().toString();
                    }
                } else if (str.equals(IL1Iii.IL1Iii(new byte[]{94, 93, 16, 66, 88, 6, 81, 93, 7, 92, 84, 1}, IL1Iii.IL1Iii(new byte[]{12, 15, 83, 0, 1, 80}, IL1Iii.IL1Iii(new byte[]{87, 14, 86, 1, 83, 0}, "b9a6c5"))))) {
                    View view5 = this.mView;
                    if (view5 != null && (view5 instanceof CheckBox)) {
                        return Boolean.toString(((CheckBox) view5).isChecked());
                    }
                } else if (str.equals(IL1Iii.IL1Iii(new byte[]{4, 87, 18, 20, 88, 21, 6, 94, 3, 2, 69, 3, 7}, IL1Iii.IL1Iii(new byte[]{81, 0, 0, 87, 82, 85}, IL1Iii.IL1Iii(new byte[]{11, 81, 2, 14, 1, 2}, "9cd8b1"))))) {
                    View view6 = this.mView;
                    if (view6 != null) {
                        if (view6 instanceof RadioGroup) {
                            return Integer.toString(((RadioGroup) view6).getCheckedRadioButtonId());
                        }
                        if (view6 instanceof Spinner) {
                            return Integer.toString(((Spinner) view6).getSelectedItemPosition());
                        }
                    }
                } else if (str.equals(IL1Iii.IL1Iii(new byte[]{81, 81, 76, 70, 6, 85, 83, 87, 76, 65, 6, 65, 66}, IL1Iii.IL1Iii(new byte[]{85, 82, 92, 5, 91, 10}, IL1Iii.IL1Iii(new byte[]{82, 95, 80, 0, 11, 81}, "19403b"))))) {
                    View view7 = this.mView;
                    if (view7 != null) {
                        if (view7 instanceof RadioGroup) {
                            RadioButton radioButton = (RadioButton) this.mView.findViewById(((RadioGroup) view7).getCheckedRadioButtonId());
                            return (radioButton == null || (text = radioButton.getText()) == null) ? BuildConfig.FLAVOR : text.toString();
                        }
                        if (view7 instanceof Spinner) {
                            Spinner spinner = (Spinner) view7;
                            lLi1LL.IL il = (lLi1LL.IL) spinner.getItemAtPosition(spinner.getSelectedItemPosition());
                            return il != null ? il.f2614IL1Iii : BuildConfig.FLAVOR;
                        }
                    }
                } else if (str.equals(IL1Iii.IL1Iii(new byte[]{2, 4, 69, 68, 95, 67, 0, 3, 71, 88, 83, 67, 16, 19, 93}, IL1Iii.IL1Iii(new byte[]{87, 81, 0, 5, 6, 7}, IL1Iii.IL1Iii(new byte[]{83, 5, 2, 82, 4, 80}, "a53f4c"))))) {
                    try {
                        View view8 = this.mView;
                        if (view8 instanceof X5WebView) {
                            return ((X5WebView) view8).getUrl();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (this.mChilds == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.mChilds.size(); i2++) {
            String uIValue = this.mChilds.get(i2).getUIValue(str, i, str2);
            if (uIValue != null) {
                return uIValue;
            }
        }
        return null;
    }

    public String getValue(int i, String str) {
        if (i < 0 || this.mValuesRead == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, String> map = this.mValuesRead.get(IL1Iii.IL1Iii(new byte[]{69, 4, 81, 81}, IL1Iii.IL1Iii(new byte[]{84, 82, 4, 6, 82, 84}, IL1Iii.IL1Iii(new byte[]{0, 82, 11, 0, 3, 0}, "ae92ba"))) + i);
        if (map == null || map.get(str) == null) {
            return null;
        }
        return map.get(str);
    }

    public View getView() {
        return this.mView;
    }

    public UI getWindow() {
        return this.mWindow;
    }

    public View inflateView(Context context) {
        return inflateViewImp(context);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) throws JSONException {
        UIMgr.getInstance().sendEvent(this.mHandle, 103, this.mIndex, z ? 1 : 0, 0, getAttribString(IL1Iii.IL1Iii(new byte[]{89, 82}, IL1Iii.IL1Iii(new byte[]{0, 14, 5, 80, 0, 84}, IL1Iii.IL1Iii(new byte[]{7, 11, 2, 83, 4, 7}, "734bea")))));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        UIMgr.getInstance().sendEvent(this.mHandle, 101, this.mIndex, 0, 0, getAttribString(IL1Iii.IL1Iii(new byte[]{12, 81}, IL1Iii.IL1Iii(new byte[]{3, 2, 14, 85, 86, 7}, IL1Iii.IL1Iii(new byte[]{95, 5, 1, 13, 81, 86}, "9289cb")))));
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) throws JSONException {
        if (this.isUserClicked) {
            UIMgr.getInstance().sendEvent(this.mHandle, 104, this.mIndex, i, 0, getAttribString(IL1Iii.IL1Iii(new byte[]{89, 0}, IL1Iii.IL1Iii(new byte[]{7, 86, 12, 2, 3, 4}, IL1Iii.IL1Iii(new byte[]{5, 7, 8, 84, 6, 5}, "250b32")))));
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void sendWebViewJsEvent(String str) {
        String attribString = getAttribString(IL1Iii.IL1Iii(new byte[]{10, 81}, IL1Iii.IL1Iii(new byte[]{90, 87, 0, 7, 6, 1}, IL1Iii.IL1Iii(new byte[]{93, 7, 0, 87, 12, 5}, "ded686"))));
        if (TextUtils.isEmpty(attribString)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(IL1Iii.IL1Iii(new byte[]{80, 6}, IL1Iii.IL1Iii(new byte[]{1, 1, 81, 92, 2, 80}, IL1Iii.IL1Iii(new byte[]{10, 91, 0, 82, 4, 7}, "28f62a"))), attribString);
            jSONObject.put(IL1Iii.IL1Iii(new byte[]{89, 75, 5, 20, 84}, IL1Iii.IL1Iii(new byte[]{1, 0, 80, 2, 11, 94}, IL1Iii.IL1Iii(new byte[]{84, 15, 85, 2, 11, 1}, "f7af39"))), str);
            UIMgr.getInstance().sendEvent(this.mHandle, 107, this.mIndex, 0, 0, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public void setAttribString(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            this.attrib.put(str, BuildConfig.FLAVOR);
        } else {
            this.attrib.put(str, str2);
        }
    }

    public void setIndex(int i) {
        this.mIndex = i;
    }

    public void setParent(UI ui) {
        this.mParent = ui;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x022f A[Catch: Exception -> 0x0255, TryCatch #2 {Exception -> 0x0255, blocks: (B:69:0x0225, B:70:0x0229, B:72:0x022f, B:74:0x0233, B:76:0x023b, B:77:0x0240, B:79:0x0244, B:81:0x0248, B:83:0x0250), top: B:104:0x0225 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0240 A[Catch: Exception -> 0x0255, TryCatch #2 {Exception -> 0x0255, blocks: (B:69:0x0225, B:70:0x0229, B:72:0x022f, B:74:0x0233, B:76:0x023b, B:77:0x0240, B:79:0x0244, B:81:0x0248, B:83:0x0250), top: B:104:0x0225 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setUIValue(java.lang.String r25, int r26, java.lang.String r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 1293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nx.assist.ui.UI.setUIValue(java.lang.String, int, java.lang.String, java.lang.String):void");
    }

    public void setValOnFlate() {
    }

    public void setValue(int i, String str, String str2) {
        if (i < 0 || TextUtils.isEmpty(str) || str2 == null || this.mValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        String str3 = IL1Iii.IL1Iii(new byte[]{70, 0, 94, 84}, IL1Iii.IL1Iii(new byte[]{0, 87, 12, 87, 87, 2}, IL1Iii.IL1Iii(new byte[]{87, 85, 2, 85, 87, 5}, "ac73c4"))) + i;
        Map<String, String> map = this.mValues.get(str3);
        if (map == null) {
            HashMap map2 = new HashMap();
            map2.put(str, str2);
            this.mValues.put(str3, map2);
        } else if (map != null) {
            map.put(str, str2);
        }
    }

    public void setWindow(UI ui) {
        this.mWindow = ui;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) throws JSONException {
        UIMgr.getInstance().sendEvent(this.mHandle, 104, this.mIndex, i, 0, getAttribString(IL1Iii.IL1Iii(new byte[]{88, 85}, IL1Iii.IL1Iii(new byte[]{1, 9, 7, 91, 5, 90}, IL1Iii.IL1Iii(new byte[]{2, 11, 4, 4, 80, 87}, "230fd5")))));
    }
}
