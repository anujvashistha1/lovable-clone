package com.codingshuttle.projects.lovable_clone.entity;


import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class ProjectMemberId {
    Long projectId;
    Long userId;
}
