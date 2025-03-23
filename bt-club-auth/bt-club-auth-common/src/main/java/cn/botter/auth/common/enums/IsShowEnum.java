package cn.botter.auth.common.enums;

import lombok.Getter;

@Getter
public enum IsShowEnum {
    ENABLE(1 , "展示"),
    UN_ENABLE(0,"不展示");

    public int code;
    public String desc;

    IsShowEnum(int code , String desc){
        this.code = code;
        this.desc = desc;
    }

    public static IsShowEnum getByCode(int codeVal){
        for(IsShowEnum resultCodeEnum :  IsShowEnum.values()){
            if (resultCodeEnum.code == codeVal){
                return resultCodeEnum;
            }
        }
        return null;
    }
}
