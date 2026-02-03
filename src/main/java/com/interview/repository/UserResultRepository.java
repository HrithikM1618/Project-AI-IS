package com.interview.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.interview.model.UserResult;
import com.interview.model.User;
import java.util.List;

public interface UserResultRepository extends JpaRepository<UserResult, Long> {
    List<UserResult> findByUserOrderByAttemptedAtDesc(User user);

    @Query("SELECT AVG(ur.score) FROM UserResult ur WHERE ur.user = :user")
    Double findAverageScoreByUser(User user);

    @Query("SELECT MAX(ur.score) FROM UserResult ur WHERE ur.user = :user")
    Integer findMaxScoreByUser(User user);

    long countByUser(User user);

    List<UserResult> findTop10ByOrderByScoreDesc();

    @Query("SELECT ur.user.username, AVG(ur.score) as avgScore FROM UserResult ur GROUP BY ur.user.username ORDER BY avgScore DESC")
    List<Object[]> findTopAverageScores();

    @Query("SELECT ur.question.category, AVG(ur.score) FROM UserResult ur WHERE ur.user = :user GROUP BY ur.question.category")
    List<Object[]> findAverageScoreByUserPerCategory(User user);

    List<UserResult> findTop10ByQuestionCategoryOrderByScoreDesc(String category);

    @Query("SELECT ur.user.username, AVG(ur.score) as avgScore FROM UserResult ur WHERE ur.question.category = :category GROUP BY ur.user.username ORDER BY avgScore DESC")
    List<Object[]> findTopAverageScoresByCategory(String category);
}
