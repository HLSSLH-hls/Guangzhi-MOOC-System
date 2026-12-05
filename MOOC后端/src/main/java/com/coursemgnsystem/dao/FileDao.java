package com.coursemgnsystem.dao;

import com.coursemgnsystem.entity.filesystem.Files;
import com.coursemgnsystem.entity.filesystem.Folders;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface FileDao extends Mapper<Files> {
    @Select("SELECT * FROM files WHERE FolderID = #{folderId}")
    List<Files> listFiles(@Param("parentFolderId") Integer folderId);

    List<Files> selectByFileIds(@Param("fileIds") List<Integer> fileIds);
}


