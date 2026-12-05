import pydot

# Create a directed graph
graph = pydot.Dot(graph_type='digraph', rankdir='LR')

# Define nodes
nodes = {
    "Users": "Users\n(user_id, name, email, role)",
    "Courses": "Courses\n(course_id, title, description, category_id)",
    "Resources": "Resources\n(resource_id, course_id, type, path)",
    "Assessments": "Assessments\n(assessment_id, course_id, type, deadline)",
    "UserCourses": "UserCourses\n(user_id, course_id, progress)",
    "UserGrades": "UserGrades\n(user_id, assessment_id, grade)",
    "CourseResourcesMapping": "CourseResourcesMapping\n(course_id, resource_id)",
    "CourseAssessmentsMapping": "CourseAssessmentsMapping\n(course_id, assessment_id)"
}

# Add nodes to the graph
for node, label in nodes.items():
    graph.add_node(pydot.Node(node, label=label, shape='record'))

# Define relationships
relationships = [
    ("Users", "UserCourses", "1:N"),
    ("Courses", "UserCourses", "1:N"),
    ("Courses", "CourseResourcesMapping", "1:N"),
    ("Resources", "CourseResourcesMapping", "1:N"),
    ("Courses", "CourseAssessmentsMapping", "1:N"),
    ("Assessments", "CourseAssessmentsMapping", "1:N"),
    ("Assessments", "UserGrades", "1:N"),
    ("Users", "UserGrades", "1:N")
]

# Add edges to the graph
for source, target, label in relationships:
    graph.add_edge(pydot.Edge(source, target, label=label))

# Save the graph to a file
output_file = "E:\个人文件和计划\个人开发的程序和项目\在线课程项目软件所在地\CourseMgnSystem\SQL语句\OOC_ER_Diagram_Updated_Windows.png"
graph.write_png(output_file)

print(f"E-R diagram saved as {output_file}")
