package cn.botter.auth.domain.convert;

import cn.botter.auth.domain.entity.AuthUserBO;
import cn.botter.auth.infra.basic.entity.AuthUser;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-04T16:29:34+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.0.z20250331-1358, environment: Java 21.0.6 (Eclipse Adoptium)"
)
public class AuthUserConvertImpl implements AuthUserConvert {

    @Override
    public AuthUser convertBoToAuthUser(AuthUserBO authUserBO) {
        if ( authUserBO == null ) {
            return null;
        }

        AuthUser authUser = new AuthUser();

        authUser.setAvatar( authUserBO.getAvatar() );
        authUser.setCreatedBy( authUserBO.getCreatedBy() );
        authUser.setCreatedTime( authUserBO.getCreatedTime() );
        authUser.setEmail( authUserBO.getEmail() );
        authUser.setExtJson( authUserBO.getExtJson() );
        authUser.setId( authUserBO.getId() );
        authUser.setIntroduce( authUserBO.getIntroduce() );
        authUser.setIsDeleted( authUserBO.getIsDeleted() );
        authUser.setNickName( authUserBO.getNickName() );
        authUser.setPassword( authUserBO.getPassword() );
        authUser.setPhone( authUserBO.getPhone() );
        authUser.setSex( authUserBO.getSex() );
        authUser.setStatus( authUserBO.getStatus() );
        authUser.setUpdateBy( authUserBO.getUpdateBy() );
        authUser.setUpdateTime( authUserBO.getUpdateTime() );
        authUser.setUserName( authUserBO.getUserName() );

        return authUser;
    }

    @Override
    public AuthUserBO convertAuthUserToBO(AuthUser authUser) {
        if ( authUser == null ) {
            return null;
        }

        AuthUserBO authUserBO = new AuthUserBO();

        authUserBO.setAvatar( authUser.getAvatar() );
        authUserBO.setCreatedBy( authUser.getCreatedBy() );
        authUserBO.setCreatedTime( authUser.getCreatedTime() );
        authUserBO.setEmail( authUser.getEmail() );
        authUserBO.setExtJson( authUser.getExtJson() );
        authUserBO.setId( authUser.getId() );
        authUserBO.setIntroduce( authUser.getIntroduce() );
        authUserBO.setIsDeleted( authUser.getIsDeleted() );
        authUserBO.setNickName( authUser.getNickName() );
        authUserBO.setPassword( authUser.getPassword() );
        authUserBO.setPhone( authUser.getPhone() );
        authUserBO.setSex( authUser.getSex() );
        authUserBO.setStatus( authUser.getStatus() );
        authUserBO.setUpdateBy( authUser.getUpdateBy() );
        authUserBO.setUpdateTime( authUser.getUpdateTime() );
        authUserBO.setUserName( authUser.getUserName() );

        return authUserBO;
    }
}
