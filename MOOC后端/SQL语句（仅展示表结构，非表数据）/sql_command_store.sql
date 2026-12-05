/*User建表语句*/
CREATE TABLE `users` (
  `id` int NOT NULL AUTO_INCREMENT,
  `Username` varchar(255) NOT NULL,
  `Password` varchar(255) NOT NULL,
  `User_info` text,
  `UserType` varchar(255) NOT NULL,
  `IsActive` tinyint(1) NOT NULL DEFAULT '1',
  `DeletedAt` timestamp NULL DEFAULT NULL,
  `CreatedAt` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE `courses_version` (/*published version*/
  `CourseVersionID` int NOT NULL AUTO_INCREMENT,
  `CourseID` int NOT NULL,
  `VersionNumber` int NOT NULL, -- 版本号，递增
  `Published_Status` varchar(255) NOT NULL,
  `CourseName` varchar(255) NOT NULL,
  `CourseCode` varchar(50) NOT NULL,
  `LearningObjective` text,
  `CourseOverview` text,
  `SubjectCategoryID` INT,
  `TeacherUserID` int NOT NULL,
  `TeacherName` varchar(255) NOT NULL,
  `Prerequisites` text,
  `ReferenceInfo` text,
  `Course_Publish_Year` int DEFAULT NULL,/*Should be set when course being published at first time or freely amend by teacher in basic_info page*/
  `CreateTime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `LastUpdated` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,/* Could be updated if not published */
  `CoursesPictureFileID` int,
  `IsDeleted` tinyint(1) NOT NULL DEFAULT '0',
  /*`SubjectCategory` varchar(100) DEFAULT NULL,*//* In future edition should be used as course map*/
  PRIMARY KEY (`CourseVersionID`),
  FOREIGN KEY (`CourseID`) REFERENCES `courses`(`CourseID`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Course建表语句*/
CREATE TABLE `courses` (
  `CourseID` int NOT NULL, -- 外键，指向 courses 表
  `CreateTime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `LastUpdated` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`CourseID`)

) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;



-- SubjectCategory 表：用于存储学科分类信息
CREATE TABLE `subjectcategory` (
   `SubjectCategoryID` INT NOT NULL AUTO_INCREMENT, -- 分类唯一标识
   `CategoryName` VARCHAR(255) NOT NULL,           -- 分类名称
   `CategorySystemName` VARCHAR(255) NOT NULL,     -- 依据的分类体系
   `ParentCategoryID` INT DEFAULT NULL,            -- 父分类ID，用于多层分类结构
   `CategoryCode` VARCHAR(50) DEFAULT NULL,        -- 分类体系代码（如 UNESCO 或其他权威分类）
   `CategoryDescription` TEXT DEFAULT NULL,        -- 分类描述
   `Depth` int default null, -- 用于记录该分类的深度比如计算机科学-离散数学-格，深度就是3
   `CreateTime` TIMESTAMP DEFAULT CURRENT_TIMESTAMP, -- 创建时间
   `Creater_ID` INT NOT NULL, -- 创建者名称
   PRIMARY KEY (`SubjectCategoryID`),
   FOREIGN KEY (`ParentCategoryID`) REFERENCES `subjectcategory`(`SubjectCategoryID`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;




CREATE TABLE `courseware_index` (
                                    `id` int NOT NULL AUTO_INCREMENT,
                                    `course_version_id` int NOT NULL,
                                    `chapter_level1` int NOT NULL,
                                    `chapter_level2` int DEFAULT NULL,
                                    `chapter_level3` int DEFAULT NULL,
                                    `chapter_level4` int DEFAULT NULL,
                                    `is_courseware` boolean NOT NULL,
                                    `title` varchar(255),
                                    `courseware_id` int NOT NULL,/*课件的ID*/
                                    `at_level` int DEFAULT '4',
                                    PRIMARY KEY (`id`),
                                    KEY `idx_course_id` (`course_version_id`),
                                    KEY `idx_courseware_id` (`courseware_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `courseware` (
                              `id` int NOT NULL AUTO_INCREMENT,
                              `type` varchar(255) NOT NULL,
                              `related_entity_id` int DEFAULT NULL,
                              `title` varchar(255) NOT NULL,
                              `description` text,
                              `content` longtext COMMENT '富文本内容（HTML 格式）',
                              `file_id` int DEFAULT NULL,
                              `file_size` bigint DEFAULT NULL COMMENT '课件文件大小，单位是字节、KB、MB等',
                              `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                              PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE `files` (
                         `FileID` int NOT NULL AUTO_INCREMENT,
                         `FileName` varchar(255) NOT NULL,
                         `FileSize` int DEFAULT NULL,
                         `FileType` varchar(50) DEFAULT NULL,
                         `CourseWareType` varchar(50) DEFAULT NULL,/*这个暂时无用，因为其难以及时更新*/
                         `UploadTime` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                         `ModifyTime` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                         `FilePath` varchar(255) DEFAULT NULL,
                         `uploaderID` int DEFAULT NULL,
                         `file_flag` mediumtext,
                         `fileNameIncludeFlag` text,
                         PRIMARY KEY (`FileID`),
                         KEY `uploaderID` (`uploaderID`),
                         CONSTRAINT `files_ibfk_1` FOREIGN KEY (`uploaderID`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE UserCourseRelationship (
    UserID INT NOT NULL,
    CourseVersionID INT NOT NULL,
#     FollowStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0: Never followed, 1: Following, 2: Followed but not anymore',
    CreateStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0: Not the creator, 1: Creator',
    CollectStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0: not collected, 1: Collected',
    LikeStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0: not liked, 1: Liked',
    Viewed TINYINT NOT NULL DEFAULT 0 COMMENT '0: Not viewed, 1: Viewed',
    RateStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0: Not rated, 1: Rated',
    RateScore INT DEFAULT 0 comment '0-5分',
    CommentStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0: No comment, 1: Commented',
#     Downloaded TINYINT NOT NULL DEFAULT 0 COMMENT '0: Not downloaded, 1: Downloaded',
#     LastInteraction TIMESTAMP NULL DEFAULT NULL COMMENT 'Timestamp of the last interaction',
#     InteractionCount INT NOT NULL DEFAULT 0 COMMENT 'Number of interactions',
    PRIMARY KEY (UserID, CourseVersionID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='User-Course Relationship Table';



CREATE TABLE UserCoursewareRelationship (
    UserID INT NOT NULL,
    CoursewareID INT NOT NULL,
    CreateStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0表示该用户非该课件创建者，1表示该课件由该用户创建',
    CollectStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0表示没有收藏，1表示被收藏',
    Viewed TINYINT NOT NULL DEFAULT 0 COMMENT '0: Not viewed, 1: Viewed',
    CommentStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0表示没有评论过，1表示评论过',
    CompleteStatus TINYINT NOT NULL DEFAULT 0 COMMENT '0表示没有完成该课件，1表示标记完成课件',
#     Downloaded TINYINT NOT NULL DEFAULT 0 COMMENT '0表示没有下载过，1表示下载过',
    PRIMARY KEY (UserID, CoursewareID),
    INDEX idx_courseware_id (CoursewareID),
    INDEX idx_user_id (UserID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户与课件关系表';


CREATE TABLE UserActionHistoryLogs (
   log_id BIGINT AUTO_INCREMENT PRIMARY KEY, -- 日志唯一ID
   object_id BIGINT NOT NULL,                -- 对象ID（唯一标识）
   object_type VARCHAR(50) NOT NULL,         -- 对象类型（如 "course", "quiz", "note"）
   action VARCHAR(50) NOT NULL,              -- 对象的操作类型（如 "create", "update", "delete"）
   metadata JSON,                            -- 附加信息（如对象的内容、属性等）
   user_id BIGINT,                           -- 操作该对象的用户ID（如果有）
   timestamp DATETIME NOT NULL               -- 操作发生的时间
);




CREATE TABLE `folders` (
   `FolderID` int NOT NULL AUTO_INCREMENT,
   `FolderName` varchar(255) NOT NULL,
   `CreateTime` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
   `ParentFolderID` int DEFAULT NULL,
   `creatorID` int DEFAULT NULL,
   `folder_flag` mediumtext,
   `folderNameIncludeFlag` text,
   `ModifyTime` timestamp NULL DEFAULT NULL,
   PRIMARY KEY (`FolderID`),
   KEY `ParentFolderID` (`ParentFolderID`),
   KEY `creatorID` (`creatorID`),
   CONSTRAINT `folders_ibfk_1` FOREIGN KEY (`ParentFolderID`) REFERENCES `folders` (`FolderID`),
   CONSTRAINT `folders_ibfk_2` FOREIGN KEY (`creatorID`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci


CREATE TABLE FileFolderRelationship (
    FileID INT,
    FolderID INT,
    PRIMARY KEY (FileID, FolderID),
    FOREIGN KEY (FileID) REFERENCES Files(FileID),
    FOREIGN KEY (FolderID) REFERENCES Folders(FolderID)
);

-- Tags 表：用于存储标签信息
CREATE TABLE `tags` (
                        `TagID` INT NOT NULL AUTO_INCREMENT,            -- 标签唯一标识
                        `TagName` VARCHAR(255) NOT NULL,               -- 标签名称
                        `TagDescription` TEXT DEFAULT NULL,            -- 标签描述
                        `Creater_ID` INT NOT NULL, -- 创建者名称
                        `CreateTime` TIMESTAMP DEFAULT CURRENT_TIMESTAMP, -- 创建时间
                        PRIMARY KEY (`TagID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 关联 Tags 和 CoursesVersion 的中间表
CREATE TABLE `course_tags` (
                               `CourseVersionID` INT NOT NULL,                -- 课程版本ID
                               `TagID` INT NOT NULL,                          -- 标签ID
                               PRIMARY KEY (`CourseVersionID`, `TagID`),
                               FOREIGN KEY (`CourseVersionID`) REFERENCES `courses_version`(`CourseVersionID`) ON DELETE CASCADE,
                               FOREIGN KEY (`TagID`) REFERENCES `tags`(`TagID`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 关联 Tags 和 Resources（如课件）的中间表
CREATE TABLE `resource_tags` (
                                 `CoursewareID` INT NOT NULL,                     -- 资源ID（假设资源表存在）
                                 `TagID` INT NOT NULL,                          -- 标签ID
                                 PRIMARY KEY (`CoursewareID`, `TagID`),
                                 FOREIGN KEY (`TagID`) REFERENCES `tags`(`TagID`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE UserComment (
                             CommentID BIGINT AUTO_INCREMENT PRIMARY KEY,
                             UserID INT NOT NULL COMMENT '评论者ID',
                             TargetType ENUM('course', 'courseware') NOT NULL COMMENT '评论对象类型',
                             TargetID INT NOT NULL COMMENT '评论对象ID',
                             ReplyToUserID INT DEFAULT NULL COMMENT '被回复的用户ID',
                             ParentCommentID BIGINT DEFAULT NULL COMMENT '父评论ID',
                             Likes INT DEFAULT 0 COMMENT '点赞数',
                             Content TEXT NOT NULL COMMENT '评论内容',
                             CreateTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             UpdateTime DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
                             IsDeleted TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除',
                             IsQuestion TINYINT NOT NULL DEFAULT 0 COMMENT '是否为提问';
                             INDEX idx_target (TargetType, TargetID),
                             INDEX idx_user (UserID),
                             INDEX idx_parent (ParentCommentID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户评论表';

CREATE TABLE CommentLikes (
                              CommentID BIGINT NOT NULL,
                              UserID INT NOT NULL,
                              CreateTime DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              PRIMARY KEY (CommentID, UserID),
                              FOREIGN KEY (CommentID) REFERENCES UserComment(CommentID) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评论点赞记录表';


