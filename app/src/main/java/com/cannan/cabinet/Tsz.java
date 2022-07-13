package com.cannan.cabinet;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/**
 * @author Ming
 * 2022/5/11
 */
public class Tsz implements Parcelable {


    String drugCode = "";
    String name = "";
    String kind = "";
    String unit = "";
    int num = 0;
    boolean clicked = false;

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.drugCode);
        dest.writeString(this.name);
        dest.writeString(this.kind);
        dest.writeString(this.unit);
        dest.writeInt(this.num);
        dest.writeByte(this.clicked ? (byte) 1 : (byte) 0);
    }

    public void readFromParcel(Parcel source) {
        this.drugCode = source.readString();
        this.name = source.readString();
        this.kind = source.readString();
        this.unit = source.readString();
        this.num = source.readInt();
        this.clicked = source.readByte() != 0;
    }

    public Tsz() {
    }

    protected Tsz(Parcel in) {
        this.drugCode = in.readString();
        this.name = in.readString();
        this.kind = in.readString();
        this.unit = in.readString();
        this.num = in.readInt();
        this.clicked = in.readByte() != 0;
    }

    public static final Parcelable.Creator<Tsz> CREATOR = new Parcelable.Creator<Tsz>() {
        @Override
        public Tsz createFromParcel(Parcel source) {
            return new Tsz(source);
        }

        @Override
        public Tsz[] newArray(int size) {
            return new Tsz[size];
        }
    };

    public static void copyfile(File fromFile, File toFile, Boolean rewrite) {
        if (!fromFile.exists()) {
            return;
        }
        if (!fromFile.isFile()) {
            return;
        }
        if (!fromFile.canRead()) {
            return;
        }
        if (!toFile.getParentFile().exists()) {
            toFile.getParentFile().mkdirs();
        }
        if (toFile.exists() && rewrite) {
            toFile.delete();
        }
        try {
            FileInputStream fosfrom = new FileInputStream(fromFile);
            FileOutputStream fosto = new FileOutputStream(toFile);
            byte bt[] = new byte[1024];
            int c;
            while ((c = fosfrom.read(bt)) > 0) {
                fosto.write(bt, 0, c); //将内容写到新文件当中
            }
            fosfrom.close();
            fosto.close();
        } catch (Exception ex) {
            Log.e("readfile", ex.getMessage());
        }
    }


}
