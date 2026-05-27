
Structure:
src/ is the source code of the K2Trace.
data/ prepares the data for the task of link recovery. You need to download the file and put it together with the src. ()

Python3.6
Required package:
numpy
sklearn
nltk
math
xml.etree.ElementTree

1. Input data
For each experiment there is a corresponding folder including a readme file with the instruction to run that experiment. 

2. Run
- Set hyperparameters properly (the default parameters are what we used in the paper);
- Specify the path of entity embeddings.

eAcni_Run.py, eTour_Run.py, and SMOS_Run.py are used to test our approach, which returns evaluation scores for the different evaluated data.

If you have any questions, please contact Chen Lei (chenlei@nfs.iscas.ac.cn).
