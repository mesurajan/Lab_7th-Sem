#include <stdio.h>
#include <math.h>

#define MAX 10

// Function to calculate entropy
float entropy(int pos, int neg)
{
    float p, n, ent = 0.0;

    if (pos == 0 || neg == 0)
        return 0.0;

    p = (float)pos / (pos + neg);
    n = (float)neg / (pos + neg);

    ent = -p * log2(p) - n * log2(n);
    return ent;
}

int main()
{
    int attributes, i;
    int totalPos, totalNeg;

    printf("Enter total positive examples: ");
    scanf("%d", &totalPos);

    printf("Enter total negative examples: ");
    scanf("%d", &totalNeg);

    float totalEntropy = entropy(totalPos, totalNeg);
    printf("\nTotal Entropy = %.4f\n", totalEntropy);

    printf("\nEnter number of attributes: ");
    scanf("%d", &attributes);

    float bestGain = -1;
    int bestAttribute = -1;

    for (i = 0; i < attributes; i++)
    {
        int values, j;
        printf("\nEnter number of values for Attribute %d: ", i + 1);
        scanf("%d", &values);

        int pos[MAX], neg[MAX];
        float weightedEntropy = 0.0;

        for (j = 0; j < values; j++)
        {
            printf("Value %d - Positive examples: ", j + 1);
            scanf("%d", &pos[j]);

            printf("Value %d - Negative examples: ", j + 1);
            scanf("%d", &neg[j]);

            int subsetTotal = pos[j] + neg[j];
            float subsetEntropy = entropy(pos[j], neg[j]);

            weightedEntropy += ((float)subsetTotal /
                                (totalPos + totalNeg)) *
                               subsetEntropy;
        }

        float infoGain = totalEntropy - weightedEntropy;

        printf("Information Gain of Attribute %d = %.4f\n", i + 1, infoGain);

        if (infoGain > bestGain)
        {
            bestGain = infoGain;
            bestAttribute = i + 1;
        }
    }

    printf("\nBest Attribute (Root Node) = Attribute %d\n", bestAttribute);
    printf("Maximum Information Gain = %.4f\n", bestGain);

    printf("\nFurther recursive splitting follows the same ID3 process.\n");

    return 0;
}
