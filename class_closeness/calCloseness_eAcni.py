# coding:utf-8
import xml.etree.ElementTree as ET
import os
import math
import operator
from collections import defaultdict

# Calculate Inverse Data Type Frequency (idtf)
def idf_select(list_words):
    doc_frequency = defaultdict(int)
    for word_list in list_words:
        # print("word_list :",word_list )
        for i in word_list:
            doc_frequency[i] += 1
    #IDF/word
    doc_num = len(list_words)
    word_idf = {}
    word_doc = defaultdict(int)
    for i in doc_frequency:
        for j in list_words:
            if i in j:
                word_doc[i] += 1
    for i in doc_frequency:
        word_idf[i] = math.log(doc_num / (word_doc[i] + 1))

    return word_idf


def xmlParse(dir):
    tree = ET.parse(dir)
    root = tree.getroot()
    package_list = []
    className = ""
    super_class_list = []
    super_interface_list = []
    field_list = []
    method_list = []
    # 遍历xml文档的第二层
    for child in root:
        if child.tag == "Id":
            pass
        elif child.tag == "Package":
            if child.text != "":
                package_list.append(child.text)
        elif child.tag == "ClassName":
            if child.text != "":
                className = child.text
        elif child.tag == "SuperClass":
            if child.text != "":
                super_class_list.append(child.text)
        elif child.tag == "SuperInterfaceList":
            if child.text != "":
                super_interface_list.append(child[0].text)
        elif child.tag == "FieldList":
            for children in child:
                # Field
                if children.tag == "Field":
                    temp_field = [0, 0]
                    for childrenen in children:
                        if childrenen.tag == "FieldType":
                            temp_field[1] = childrenen.text
                    field_list.append(tuple(temp_field))
        elif child.tag == "MethodList":
            for children in child:
                # Method
                if children.tag == "Method":
                    temp_method = [0, 0, [], []]
                    for childrenen in children:
                        if childrenen.tag == "MethodName":
                            temp_method[0] = childrenen.text
                        elif childrenen.tag == "ReturnType":
                            temp_method[1] = childrenen.text
                        elif childrenen.tag == "ParameterList":
                            for childrenenen in childrenen:
                                if childrenenen.tag == "ParameterType":
                                    temp_method[2].append(childrenenen.text)
                        elif childrenen.tag == "ThrowExceptionList":
                            for childrenenen in childrenen:
                                if childrenenen.tag == "ExceptionType":
                                    temp_method[3].append(childrenenen.text)
                    method_list.append(tuple(temp_method))

    return (className, package_list, super_class_list, super_interface_list, field_list, method_list)


def xmlParseToTriple(file_name,xmlParseResult):
    # basic_type = ['byte', 'short', 'int', 'long', 'float', 'double', 'char', 'String', 'boolean', 'void', 'Date']
    basic_type = ['byte', 'short', 'int', 'long', 'float', 'double', 'char', 'String', 'boolean', 'void', 'Date', 'Connection','java.util.Date']
    (className,package_list,super_class_list,super_interface_list,field_list,method_list) = xmlParseResult
    file_name = file_name.replace(".xml","")
    # if file_name != className:
    #     print(file_name)
    file = []
    file_list = []
    for field in field_list:
        if field[1] is not None and field[1] not in basic_type:
            file.append(file_name+"\t"+field[1]+"\tfield_type")
            file_list.append(field[1])
    for method in method_list:
        if method[1] is not None and method[1] not in basic_type:
            file.append(file_name+"\t"+method[1]+"\treturn_type")
            file_list.append(method[1])
        for para in method[2]:
            if para is not None and para not in basic_type:
                file.append((file_name+"\t"+para+"\tparameter"))
                file_list.append(para)

    return file_name, file_list


def file_path(file_dir):
    for root, dirs, files in os.walk(file_dir):
        # print(root, end=' ')
        # print(dirs, end=' ')
        # print(files)
        # print(os.walk(file_dir))
        return root, dirs, files


def class_closeness():
    with open("./data/eAnci/eAnci_class2name.txt", "r", encoding="utf-8") as files:
        class2name = {}
        className = []
        for file in files:
            items = file.split('\t')
            class_number = items[0]
            class_name = items[1].strip('\n')
            class2name[class_number] = class_name
            className.append(class_name)
    # print(class2name)

    root, dirs, files = file_path("./data/eAnci/eAnci_xml/")
    closeness_list = []
    data_type_list = []
    data_type_dic = []
    class_name_list = []
    for file in files:
        class_name, type_list = xmlParseToTriple(file,xmlParse(root+file))
        type_list = list(set(type_list).intersection(set(className)))
        # print(class_name, list(set(type_list).intersection(set(className))))
        if len(type_list) != 0:
            data_type_list.append(type_list)
            class_name_list.append(class_name)
    # print(class_name_list)
    class_dic = (dict(zip(class_name_list, data_type_list)))
    # print(class_dic)
    idf_res = idf_select(data_type_list)
    # print(idf_res)
    for i in range(len(class_name_list)):
        for j in range(len(class_name_list)):
            if  class_name_list[i] != class_name_list[j]:
                idf_intersection_res = 0.0
                idf_union_res = 0.0
                intersections = list(set(class_dic[class_name_list[i]]).intersection(set(class_dic[class_name_list[j]])))
                unions = list(set(class_dic[class_name_list[i]]).union(set(class_dic[class_name_list[j]])))
                # sum of idf intersection
                for intersection in intersections:
                    idf_intersection_res += idf_res[intersection]
                # sum of idf union
                for union in unions:
                    idf_union_res += idf_res[union]
                # closeness_data_type
                closeness = round(float(idf_intersection_res/idf_union_res),2)
                if closeness != 0:
                    # print("closeness_data_type:", class_name_list[i], class_name_list[j], closeness, 'data_type')
                    closeness_data_type = class2name[class_name_list[i]] + '\t' + class2name[class_name_list[j]] + '\t' + str(
                        closeness) + '\t' + "data_type"
                    closeness_list.append(closeness_data_type)
    # print("data_type",len(closeness_list))
    with open("./data/eAnci/eAnci_ea2class.txt", "r", encoding="utf-8") as files:
        method_statics = []
        sub_method_static = set()
        class_number = []
        result = []
        for file in files:
            items = file.split('\t')
            label = items[2].strip('\n')
            name = items[1]
            number = items[0]
            if label == 'class' and number not in class_number:
                if len(sub_method_static) != 0:
                    method_statics.append(str(len(sub_method_static)))
                    # print(str(len(sub_method_static)))
                    sub_res = class_number[len(class_number) - 1]+ '\t' + str(len(sub_method_static))
                    result.append(sub_res)
                class_number.append(number)
                sub_method_static = set()
                sub_class = []
            elif label == 'method' and number in class_number:
                sub_method_static.add(name)
                # print("res", number,len(sub_method_static))
                res = number+'\t'+str(len(sub_method_static))
                sub_class.append(res)
        result.append(res)
        # print(result)
        class_statics = {}
        for res in result:
            items = res.split('\t')
            cc = items[0]
            number = items[1]
            class_statics[cc] = number
        # print(class_statics)

    with open("./data/eAnci/eAnci_invocation.txt", "r", encoding="utf-8") as files:
        for file in files:
            # print(file)
            items = file.split('\t')
            source_number = items[0]
            target_number = items[2]
            invocayion = float(items[4].strip('\n'))

            a = float(2 * invocayion)
            # b = float(class_statics[target_number]) + float(class_statics[source_number])
            b = c = 0
            indegree = []
            outdegree = []
            with open("./data/eAnci/eAnci_invocation.txt", "r", encoding="utf-8") as filesA:
                for file_1 in filesA:
                    items_1 = file_1.split('\t')
                    source_number_1 = items_1[0]
                    target_number_1 = items_1[2]
                    invocayion_1 = float(items_1[4].strip('\n'))
                    if source_number_1 != source_number and target_number_1 == target_number:
                        # b = invocayion + invocayion_1
                        b += 1
                    elif source_number_1 == source_number and target_number_1 != target_number:
                        # c = invocayion + invocayion_1
                        c += 1
                    # print(invocayion,a,b)
                closeness = round(float(a)/float((b+invocayion) + (invocayion+c)), 2)
                # closeness1 = round(float(a) / float(class_statics[source_number] + class_statics[target_number]), 2)
                # print("closeness_method_call:",source_number,target_number, closeness, "method_call")
                closeness_method_call = class2name[source_number] + '\t' + class2name[target_number] + '\t' + str(closeness) + '\t' + "method_call"
                closeness_list.append(closeness_method_call)
    # print("method_call",len(closeness_list))
    return closeness_list


if __name__ == '__main__':
    class_closeness()

