package com.example.helpdesk.repository;

import com.example.helpdesk.entity.AttachmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttachmentRepo extends JpaRepository<AttachmentEntity,Long> {

}
