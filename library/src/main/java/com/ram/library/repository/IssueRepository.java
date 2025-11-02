package com.ram.library.repository;

import com.ram.library.model.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue,Long> {
    List<Issue> findByMember_MemberId(Long memberId);

    List<Issue> findByBooks_BookId(Long bookId);
}
