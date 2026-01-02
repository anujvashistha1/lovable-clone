package com.codingshuttle.projects.lovable_clone.mapper;

import com.codingshuttle.projects.lovable_clone.dto.member.MemberResponse;
import com.codingshuttle.projects.lovable_clone.entity.ProjectMember;
import com.codingshuttle.projects.lovable_clone.entity.User;
import com.codingshuttle.projects.lovable_clone.enums.ProjectRole;
import java.time.Instant;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-20T17:27:26+0530",
    comments = "version: 1.6.0, compiler: javac, environment: Java 22.0.2 (Amazon.com Inc.)"
)
@Component
public class ProjectMemberMapperImpl implements ProjectMemberMapper {

    @Override
    public MemberResponse toProjectMemberResponseFromOwner(User owner) {
        if ( owner == null ) {
            return null;
        }

        Long userId = null;
        String username = null;
        String name = null;

        userId = owner.getId();
        username = owner.getUsername();
        name = owner.getName();

        ProjectRole role = ProjectRole.VIEWER;
        String avatarUrl = null;
        Instant invitedAt = null;

        MemberResponse memberResponse = new MemberResponse( userId, username, name, avatarUrl, role, invitedAt );

        return memberResponse;
    }

    @Override
    public MemberResponse toProjectMemberResponseFromMember(ProjectMember projectMember) {
        if ( projectMember == null ) {
            return null;
        }

        String username = null;
        Long userId = null;
        String name = null;
        ProjectRole role = null;
        Instant invitedAt = null;

        username = projectMemberUserUsername( projectMember );
        userId = projectMemberUserId( projectMember );
        name = projectMemberUserName( projectMember );
        role = projectMember.getProjectRole();
        invitedAt = projectMember.getInvitedAt();

        String avatarUrl = null;

        MemberResponse memberResponse = new MemberResponse( userId, username, name, avatarUrl, role, invitedAt );

        return memberResponse;
    }

    private String projectMemberUserUsername(ProjectMember projectMember) {
        User user = projectMember.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getUsername();
    }

    private Long projectMemberUserId(ProjectMember projectMember) {
        User user = projectMember.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }

    private String projectMemberUserName(ProjectMember projectMember) {
        User user = projectMember.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getName();
    }
}
