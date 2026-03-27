// WAP IN C TO IMPLEMENT SUPPORT VECTOR MACHINE (LINEAR SVM)

#include <stdio.h>

#define LEARNING_RATE 0.1
#define EPOCHS 100

int main()
{
    // Training Data (2 features, binary class: -1 and 1)
    float X[4][2] = {
        {2, 3},
        {1, 1},
        {-2, -1},
        {-3, -2}};

    int Y[4] = {1, 1, -1, -1};

    float w[2] = {0, 0};
    float b = 0;

    int i, j, epoch;

    // Training
    for (epoch = 0; epoch < EPOCHS; epoch++)
    {
        for (i = 0; i < 4; i++)
        {
            float linear_output = 0;

            for (j = 0; j < 2; j++)
                linear_output += w[j] * X[i][j];

            linear_output += b;

            if (Y[i] * linear_output < 1)
            {
                for (j = 0; j < 2; j++)
                    w[j] += LEARNING_RATE * Y[i] * X[i][j];

                b += LEARNING_RATE * Y[i];
            }
        }
    }

    // Testing Sample
    float test[2] = {3, 2};
    float result = w[0] * test[0] + w[1] * test[1] + b;

    if (result >= 0)
        printf("Predicted Class: 1\n");
    else
        printf("Predicted Class: -1\n");

    return 0;
}
