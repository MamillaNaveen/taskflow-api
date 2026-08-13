package com.example.TaskFlow.specification;

import com.example.TaskFlow.entity.Priority;
import com.example.TaskFlow.entity.Status;
import com.example.TaskFlow.entity.Task;
import org.springframework.data.jpa.domain.Specification;

public class TaskSpecification {

    public static Specification<Task> hasKeyword(String keyword) {

        return (root, query, criteriaBuilder) -> {

            if (keyword == null || keyword.isBlank()) {
                return null;
            }

            return criteriaBuilder.or(

                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get("title")),
                            "%" + keyword.toLowerCase() + "%"
                    ),

                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get("description")),
                            "%" + keyword.toLowerCase() + "%"
                    )
            );
        };
    }


    public static Specification<Task> hasPriority(Priority priority) {

        return (root, query, criteriaBuilder) -> {

            if (priority == null) {
                return null;
            }

            return criteriaBuilder.equal(
                    root.get("priority"),
                    priority
            );
        };
    }


    public static Specification<Task> hasStatus(Status status) {

        return (root, query, criteriaBuilder) -> {

            if (status == null) {
                return null;
            }

            return criteriaBuilder.equal(
                    root.get("status"),
                    status
            );
        };
    }
}