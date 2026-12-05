package com.coursemgnsystem.entity.filesystem;

import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "FileFolderRelationship")
public class FileFolderRelationship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FileID")
    private Integer fileId;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FolderID")
    private Integer folderID;

    // Getters and Setters
    // ...
}
