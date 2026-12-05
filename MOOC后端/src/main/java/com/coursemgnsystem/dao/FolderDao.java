package com.coursemgnsystem.dao;

import com.coursemgnsystem.entity.filesystem.Folders;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface FolderDao extends Mapper<Folders> {
    @Select("SELECT * FROM folders WHERE ParentFolderID = #{parentFolderId}")
    List<Folders> listFolders(@Param("parentFolderId") Integer parentFolderId);
}
