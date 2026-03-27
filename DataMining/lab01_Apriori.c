#include <stdio.h>

int main()
{

    int T, I, min_sup;
    int D[10][10];

    int L[50][10];
    int Lsize[50];
    int Lcount = 0;

    printf("Enter number of transactions: ");
    scanf("%d", &T);

    printf("Enter number of items: ");
    scanf("%d", &I);

    printf("Enter minimum support count: ");
    scanf("%d", &min_sup);

    printf("\nEnter transaction data:\n");
    for (int i = 0; i < T; i++)
    {
        for (int j = 0; j < I; j++)
        {
            scanf("%d", &D[i][j]);
        }
    }

    printf("\nL1 Frequent Itemsets:\n");

    for (int i = 0; i < I; i++)
    {
        int count = 0;

        for (int t = 0; t < T; t++)
        {
            if (D[t][i] == 1)
                count++;
        }

        if (count >= min_sup)
        {
            L[Lcount][0] = i;
            Lsize[Lcount] = 1;
            printf("{%d} support=%d\n", i + 1, count);
            Lcount++;
        }
    }

    int start = 0;
    int prevCount = Lcount;

    if (prevCount > 1)
    {

        printf("\nL2 Frequent Itemsets:\n");

        for (int i = 0; i < prevCount; i++)
        {
            for (int j = i + 1; j < prevCount; j++)
            {

                int item1 = L[start + i][0];
                int item2 = L[start + j][0];
                int count = 0;

                for (int t = 0; t < T; t++)
                {
                    if (D[t][item1] == 1 && D[t][item2] == 1)
                        count++;
                }

                if (count >= min_sup)
                {
                    L[Lcount][0] = item1;
                    L[Lcount][1] = item2;
                    Lsize[Lcount] = 2;
                    printf("{%d %d} support=%d\n",
                           item1 + 1, item2 + 1, count);
                    Lcount++;
                }
            }
        }
    }

    printf("\nFinal Frequent Itemsets:\n");
    for (int i = 0; i < Lcount; i++)
    {
        printf("{ ");
        for (int j = 0; j < Lsize[i]; j++)
            printf("%d ", L[i][j] + 1);
        printf("}\n");
    }

    return 0;
}