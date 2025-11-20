import matplotlib.pyplot as plt
import pandas as pd

df = pd.read_csv('C:/Users/denis/Documents/QMUL Comp Sci Year 3/ECS658U Further OOP/labs/GraphData.csv')

xValues = df['xValues']
plt.figure(figsize=(10, 6))
for column in df.columns[1:]:
    plt.plot(xValues, df[column], label=column)

plt.xlabel('n appends')
plt.ylabel('Time (ms)')
plt.title('Time for n appends')

plt.legend()
plt.show()