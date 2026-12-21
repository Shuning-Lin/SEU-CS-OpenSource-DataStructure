#include<iostream>
#include<stack>
#include<map>
using namespace std;

map<char,int> weight;

int main()
{
    weight['+'] = 1;
    weight['-'] = 1;
    weight['*'] = 2;
    weight['/'] = 2;
    weight['('] = 0;
    // weight[')'] = 0;

    int T;cin>>T;
    for(int i=0;i<T;i++)
    {
        string str;cin>>str;
        stack<char> operators;
        for(char temp:str)
        {
            if(temp>='a' and temp<='z')
                cout<<temp;

            else if(temp=='(')
                operators.push('(');
            else if(temp==')')
            {
                while(operators.top()!='(')
                {    
                    cout<<operators.top();
                    operators.pop();
                }
                operators.pop();
            }

            else if(operators.empty() or weight[temp]>weight[operators.top()])
                operators.push(temp);
            else
            {
                while(!operators.empty() and weight[operators.top()]>=weight[temp])
                {
                    cout<<operators.top();
                    operators.pop();
                }
                operators.push(temp);
            }              
        }
        while(!operators.empty())
        {
            cout<<operators.top();
            operators.pop();
        }
        cout<<'\n';
    }
    return 0;
}