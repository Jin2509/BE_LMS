package com.lms.domain.course.repository;

import com.lms.domain.course.entity.ClassMember;
import com.lms.domain.course.entity.ClassMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClassMemberRepository extends JpaRepository<ClassMember, ClassMemberId> {
    List<ClassMember> findByCourseClassId(Integer classId);

    long countByCourseClassId(Integer classId);
}
