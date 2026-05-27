# coding:utf-8
import numpy as np
# import extendTrainData
import data_util.openTxt as openTxt
import warnings
warnings.filterwarnings('ignore')
# from trainGenerate.eAnciTrainGenerate import generateTrain
from svm_model.classifierModel import train_eAcni
from sklearn import metrics
from class_closeness.calCloseness_eAcni import class_closeness

# increase amounts of training set by inference rules
def Expend_Train(train_data, test_data, x_test_triple, closeness_list):
    print("Expand_Training_Set")
    reasonResult = set()
    for eviTrian in train_data:
        if eviTrian[2] == "oracle_link":
            for closeness in closeness_list:
                items = closeness.split('\t')
                source_class = items[1]
                sink_class = items[0]
                type = items[3]
                class_dependency = float(items[2])
                if eviTrian[1] == source_class and class_dependency >= 0.7 and type == "method_call":
                    # print("class_dependency:", class_dependency)
                    reasonResult.add((eviTrian[0], sink_class, "oracle_link"))
                elif eviTrian[1] == source_class and class_dependency >= 0.9 and type == "data_type":
                    # print("class_dependency:", class_dependency)
                    reasonResult.add((eviTrian[0], sink_class, "oracle_link"))
                elif eviTrian[1] == sink_class and class_dependency >= 0.9 and type == "data_type":
                    # print("class_dependency:", class_dependency)
                    reasonResult.add((eviTrian[0], source_class, "oracle_link"))
    print("Inference_Result:", reasonResult)
    print("Inference_Result_Number:",len(reasonResult))
    for reaTrian in reasonResult:
        train_data.append((reaTrian))
        # test_data.remove((reaTrian))
        # x_test_triple.remove((reaTrian))
    train_orcale_num, train_orcale = openTxt.openTrain("./data/eAnci/train_data_0/DKRL_trainZ.txt")
    orcale_list = []
    for triplet in train_orcale:
        if triplet[2] == "oracle_link":
            orcale_list.append(triplet)
    # print("orcale_list:", orcale_list)
    evaluate_list = []
    for reaTrian in reasonResult:
        if reaTrian in orcale_list:
            # print("reaTrian:", reaTrian)
            evaluate_list.append(reaTrian)
    print("evaluate_list:", evaluate_list)
    print("Inference_Result:", reasonResult)
    print("correct:", len(evaluate_list)/len(reasonResult))
    # print("evaluate_list:", evaluate_list)

    return train_data, test_data, x_test_triple


def get_result(test_y, predict_y):
    test_y = np.array(test_y)
    precision = metrics.precision_score(test_y, predict_y)
    recall = metrics.recall_score(test_y, predict_y)
    accuracy = metrics.accuracy_score(test_y, predict_y)
    f1_score = metrics.f1_score(test_y, predict_y)

    precision = "%.4f" % precision
    recall = "%.4f" % recall
    f1_score = "%.4f" % f1_score
    accuracy = "%.4f" % accuracy
    print("Precision", "\t", "Recall", "\t", "Accuracy", "\t", "F1-score")
    print(precision, "\t", recall, "\t", accuracy, "\t", f1_score)
    return precision, recall, accuracy, f1_score


def loadData(dir1, dir2):
    with open(dir1, encoding="utf-8") as file:
        lines = file.readlines()
    with open(dir2, encoding="utf-8") as file:
        ids = file.readlines()
    vec_dict = {}
    for index, (line, id) in enumerate(zip(lines, ids)):
        temp_list = []
        for i in line.split("\t")[0:-1]:
            # print("float(i)",float(i))
            temp_list.append(float(i))
        vec_dict[id.split("\t")[0]] = temp_list
        # print("vec_dict:",vec_dict )

    return vec_dict

def vector_sub(vector1, vector2):

    res = []
    for v1, v2 in zip(vector1, vector2):
        res.append(v1 - v2)
    return res

def vector_plus(vector1, vector2):
    res = []
    for v1, v2 in zip(vector1, vector2):
        res.append(v1 - v2)
    return res

def DataFormat(dkrlTrain, TrainN, DkrlTest, ClassiferTestTriples, entity2vec):

    x_train = []
    y_train = []
    x_test = []
    y_test = []
    x_test_triple = []

    # postive samples
    for triple in dkrlTrain:
        matrix_vector = []
        if triple[2] != "oracle_link":
            continue
        featrue_vectors =  vector_sub(entity2vec[triple[0]],entity2vec[triple[1]])
        for vectors in featrue_vectors:
            matrix_vector.append(float(vectors))
        if np.isnan(matrix_vector).any():
            print(triple)
        # train vectors
        x_train.append(matrix_vector)
        # train label 1
        y_train.append(1)
    # negtive samples
    for triple in TrainN:
        featrue_vectors = vector_sub(entity2vec[triple[0]],entity2vec[triple[1]])
        matrix_vector = []
        for vector in featrue_vectors:
            matrix_vector.append(float(vector))
        x_train.append(matrix_vector)
        y_train.append(0)

    for triple in ClassiferTestTriples:
        featrue_vectors =  vector_sub(entity2vec[triple[0]],entity2vec[triple[1]])
        matrix_vector = []
        for vectors in featrue_vectors:
            matrix_vector.append(float(vectors))
        if np.isnan(matrix_vector).any():
            print(triple)
        if triple in DkrlTest:
            x_test.append(matrix_vector)
            x_test_triple.append(triple)
            y_test.append(1)
        else:
            x_test.append(matrix_vector)
            x_test_triple.append(triple)
            y_test.append(0)

    return x_train, y_train, x_test, y_test, x_test_triple


if __name__ == '__main__':
    entity2vec = loadData("./data/eAnci/train_data/entity2vec.bern", "./data/eAnci/train_data_1/entity2id.txt")
    oracle_num, oracleList = openTxt.openOracle("./data/eAnci/oracle/oracle line.txt")

    for i in range(9):
        i += 1
        dkrl_train_num, dkrl_train = openTxt.openTrain("./data/eAnci/train_data_" + str(i) + "/DKRL_trainZ.txt")
        dkrl_test_num, dkrl_test = openTxt.openTrain("./data/eAnci/train_data_" + str(i) + "/DKRL_testZ.txt")
        trainZ_N_num, trainZ_N = openTxt.openTrain("./data/eAnci/train_data_" + str(i) + "/trainZ_N.txt")
        ClassiferTestTriples_Num, ClassiferTestTriples = openTxt.openTrain("./data/eAnci/train_data_" + str(i) + "/Classifer_test_Z.txt")
        x_train, y_train, x_test, y_test, x_test_triple = DataFormat(dkrl_train, trainZ_N, dkrl_test,
                                                                     ClassiferTestTriples,entity2vec)
        y_predict = train_eAcni(x_train, y_train, x_test, y_test)
        precissio, recall, acc, f1 = get_result(y_test, y_predict)
        print("### Initial " + str(i * 10) + "% without extend train data ###")
        closeness_list = class_closeness()
        print("closeness_list:", closeness_list)
        dkrl_train_ex, dkrl_test_ex, ClassiferTestTriples_ex = Expend_Train(dkrl_train, dkrl_test, ClassiferTestTriples, closeness_list)
        x_train_ex, y_train_ex, x_test_ex, y_test_ex, x_test_triple_ex = DataFormat(dkrl_train_ex, trainZ_N, dkrl_test, ClassiferTestTriples,entity2vec)
        y_predict_ex = train_eAcni(x_train_ex, y_train_ex, x_test_ex, y_test_ex)
        precissio, recall, acc, f1 = get_result(y_test, y_predict_ex)
        print("### Initial " + str(i * 10) + "% with extend train data ###")
        print("----------------------------------------------")