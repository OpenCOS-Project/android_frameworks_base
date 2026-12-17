package com.oplus.app;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusAppDynamicFeatureData implements Parcelable {
    public static final Creator<OplusAppDynamicFeatureData> CREATOR = new Creator<OplusAppDynamicFeatureData>() {
        @Override
        public OplusAppDynamicFeatureData createFromParcel(Parcel in) {
            return new OplusAppDynamicFeatureData(in);
        }

        @Override
        public OplusAppDynamicFeatureData[] newArray(int size) {
            return new OplusAppDynamicFeatureData[size];
        }
    };

    public OplusAppDynamicFeatureData() {
    }

    protected OplusAppDynamicFeatureData(Parcel in) {
        mActivityName = (java.lang.String) in.readValue(getClass().getClassLoader());
        mComponentNames = (java.util.Map) in.readValue(getClass().getClassLoader());
        mDatabaseNames = (java.util.List) in.readValue(getClass().getClassLoader());
        mIdNames = (java.util.Map) in.readValue(getClass().getClassLoader());
        mPackageName = (java.lang.String) in.readValue(getClass().getClassLoader());
        mTexts = (java.util.List) in.readValue(getClass().getClassLoader());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(mActivityName);
        dest.writeValue(mComponentNames);
        dest.writeValue(mDatabaseNames);
        dest.writeValue(mIdNames);
        dest.writeValue(mPackageName);
        dest.writeValue(mTexts);
    }

    public java.lang.String mActivityName;

    public java.util.Map mComponentNames;

    public java.util.List mDatabaseNames;

    public java.util.Map mIdNames;

    public java.lang.String mPackageName;

    public java.util.List mTexts;

    public OplusAppDynamicFeatureData(com.oplus.app.OplusAppDynamicFeatureData arg0) {
        this.mActivityName = arg0.mActivityName;
        this.mComponentNames = arg0.mComponentNames;
        this.mDatabaseNames = arg0.mDatabaseNames;
        this.mIdNames = arg0.mIdNames;
        this.mPackageName = arg0.mPackageName;
        this.mTexts = arg0.mTexts;
    }

    public java.lang.String getActivityName() {
        return mActivityName;
    }

    public java.util.Map getComponentNames() {
        return mComponentNames;
    }

    public java.util.List getDatabaseNames() {
        return mDatabaseNames;
    }

    public java.util.Map getIdNames() {
        return mIdNames;
    }

    public java.lang.String getPackageName() {
        return mPackageName;
    }

    public java.util.List getTexts() {
        return mTexts;
    }

    public void readFromParcel(android.os.Parcel arg0) {
    }

    public void setActivityName(java.lang.String arg0) {
        this.mActivityName = arg0;
    }

    public void setComponentNames(java.util.Map arg0) {
        this.mComponentNames = arg0;
    }

    public void setDatabaseNames(java.util.List arg0) {
        this.mDatabaseNames = arg0;
    }

    public void setIdNames(java.util.Map arg0) {
        this.mIdNames = arg0;
    }

    public void setPackageName(java.lang.String arg0) {
        this.mPackageName = arg0;
    }

    public void setTexts(java.util.List arg0) {
        this.mTexts = arg0;
    }
}
