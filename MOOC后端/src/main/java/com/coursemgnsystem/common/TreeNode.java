package com.coursemgnsystem.common;

import java.util.ArrayList;
import java.util.List;

public class TreeNode<T> {

    private Integer id; // 当前节点的唯一标识
    private String label; // 显示在树节点上的标签
    private T data; // 具体的实体类数据
    private List<TreeNode<T>> children; // 子节点列表

    public TreeNode() {
        this.children = new ArrayList<>();
    }

    public TreeNode(Integer id, String label, T data) {
        this.id = id;
        this.label = label;
        this.data = data;
        this.children = new ArrayList<>();
    }

    // Getter 和 Setter 方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public List<TreeNode<T>> getChildren() {
        return children;
    }

    public void setChildren(List<TreeNode<T>> children) {
        this.children = children;
    }

    // 添加子节点
    public void addChild(TreeNode<T> child) {
        this.children.add(child);
    }

    @Override
    public String toString() {
        return "TreeNode{" +
                "id=" + id +
                ", label='" + label + '\'' +
                ", data=" + data +
                ", children=" + children +
                '}';
    }
}