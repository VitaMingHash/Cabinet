package com.cannan.cabinet.add.bean;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * @author Ming
 * 2022/5/11
 */
public class CreateAddBillBean implements Parcelable {

    public String drugCode = "";
    public String name = "";
    public String kind = "";
    public String unit = "";
    public int num = 1;
    public boolean clicked = false;

    @Override
    public String toString() {
        return "CreateAddBillBean{" +
                "drugCode='" + drugCode + '\'' +
                ", name='" + name + '\'' +
                ", kind='" + kind + '\'' +
                ", unit='" + unit + '\'' +
                ", num=" + num +
                ", clicked=" + clicked +
                '}';
    }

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

    public CreateAddBillBean() {
    }

    protected CreateAddBillBean(Parcel in) {
        this.drugCode = in.readString();
        this.name = in.readString();
        this.kind = in.readString();
        this.unit = in.readString();
        this.num = in.readInt();
        this.clicked = in.readByte() != 0;
    }

    public static final Parcelable.Creator<CreateAddBillBean> CREATOR = new Parcelable.Creator<CreateAddBillBean>() {
        @Override
        public CreateAddBillBean createFromParcel(Parcel source) {
            return new CreateAddBillBean(source);
        }

        @Override
        public CreateAddBillBean[] newArray(int size) {
            return new CreateAddBillBean[size];
        }
    };
}
