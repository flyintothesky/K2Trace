# coding:utf-8
import numpy as np
from sklearn.svm import SVC
from sklearn.model_selection import GridSearchCV
import warnings
warnings.filterwarnings('ignore')


# SVM
def SVM_model_grid(train_x, train_y, test_x):
    svc = SVC(kernel='poly', class_weight='balanced')
    coef = [0.0,0.1,0.2,0.3,0.4,0.5]
    c_range = np.logspace(-10, 15, 13, base=2)
    degree = [3,4,5]
    gamma_range = np.logspace(-9, 6, 11, base=2)

    param_grid = [{'kernel': ["poly"], 'C': c_range, "gamma":gamma_range,"degree":degree}]
    grid = GridSearchCV(svc, param_grid,cv=3, scoring="f1",n_jobs=-1)
    # train
    model = grid.fit(train_x, train_y)
    print(model.best_estimator_)
    predict_y = model.predict(test_x)
    return predict_y

def SVM_model_S(train_x, train_y, test_x):
    model = SVC(C=0.0175, cache_size=200, class_weight='balanced', coef0=0.0,
        decision_function_shape='ovr', degree=3, gamma=2.828, kernel='poly',
        max_iter=-1, probability=False, random_state=None, shrinking=True,
        tol=0.001, verbose=False)
    model.fit(train_x, train_y)
    predict_y = model.predict(test_x)
    return predict_y

def SVM_model_O(train_x, train_y, test_x):
    model = SVC(C=32768.0, cache_size=200, class_weight='balanced',
                            coef0=0.0, decision_function_shape='ovr', degree=4,
                            gamma=0.0442, kernel='poly', max_iter=-1, probability=False,
                            random_state=None, shrinking=True, tol=0.001, verbose=False)
    model.fit(train_x, train_y)
    predict_y = model.predict(test_x)
    return predict_y

def train(train_x,train_y,test_x,test_y):
    # convert to numpy array
    train_x = np.array(train_x)
    train_y = np.array(train_y)
    test_x = np.array(test_x)
    test_y = np.array(test_y)

    predict_y = SVM_model_O(train_x, train_y, test_x)
    return predict_y

def train_smos(train_x, train_y, test_x, test_y):
    # convert to numpy array
    train_x = np.array(train_x)
    train_y = np.array(train_y)
    test_x = np.array(test_x)
    test_y = np.array(test_y)

    predict_y = SVM_model_S(train_x, train_y, test_x)
    return predict_y

def train_eAcni(train_x, train_y, test_x, test_y):
    # convert to numpy array
    train_x = np.array(train_x)
    train_y = np.array(train_y)
    test_x = np.array(test_x)
    test_y = np.array(test_y)

    predict_y = SVM_model_S(train_x, train_y, test_x)
    return predict_y
