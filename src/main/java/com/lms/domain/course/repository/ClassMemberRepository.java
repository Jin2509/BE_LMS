package com.lms.domain.course.repository;

import com.lms.domain.course.entity.ClassMember;
import com.lms.domain.course.entity.ClassMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassMemberRepository extends JpaRepository<ClassMember, ClassMemberId> {
}
