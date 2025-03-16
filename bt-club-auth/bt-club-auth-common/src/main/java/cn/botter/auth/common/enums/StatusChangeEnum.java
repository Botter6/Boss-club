package cn.botter.auth.common.enums;

import lombok.Getter;

@Getter
public enum StatusChangeEnum {
    OPEN(1 , "启用"),
    CLOSE(0,"禁用");

    public int code;
    public String desc;

    StatusChangeEnum(int code , String desc){
        this.code = code;
        this.desc = desc;
    }

    public static StatusChangeEnum getByCode(int codeVal){
        for(StatusChangeEnum resultCodeEnum :  StatusChangeEnum.values()){
            if (resultCodeEnum.code == codeVal){
                return resultCodeEnum;
            }
        }
        return null;
    }
}
