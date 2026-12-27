import pandas as pd

def createDataframe(student_data: List[List[int]]) -> pd.DataFrame:
    d= {
       "student_id":[],
        "age":[]
    }
    for i in range(0,len(student_data)):
            d["student_id"].append(student_data[i][0])
            d["age"].append(student_data[i][1])
    df=pd.DataFrame(d)
    return df

    