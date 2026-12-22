#include<iostream>
#include<variant>
#include<queue>
#include<sstream>
#include<limits>
#include<map>
#include<stack>
using namespace std;

map<char,int>weight;

queue<variant<int,char>> postfix(istringstream& istr)
{
    queue<variant<int,char>> order;
    stack<char> operators;
    char c;
    while(istr>>c and c!='#')
    {
        if(isdigit(c))
        {
            istr.putback(c);
            int num;istr>>num;
            order.push(num);
        }
        else
        {
            if(c=='(')
                operators.push('(');
            else if(c==')')
            {
                while(operators.top()!='(')
                {
                    order.push(operators.top());
                    operators.pop();
                }
                operators.pop();
            }
            else
            {
                while(!operators.empty() and weight[operators.top()]>=weight[c])
                {
                    order.push(operators.top());
                    operators.pop();
                }
                operators.push(c);
            }
        }
    }
    while(!operators.empty())
    {
        order.push(operators.top());
        operators.pop();
    }
    return order;
}

int main()
{
    weight['+']=1;
    weight['-']=1;
    weight['*']=2;
    weight['/']=2;
    weight['(']=0;


    int T;cin>>T;cin.ignore(numeric_limits<streamsize>::max(),'\n');
    for(int i=0;i<T;i++)
    {
        string str;getline(cin,str);
        istringstream istr(str);
        queue<variant<int,char>> order = postfix(istr);

        stack<int> result;
        while(!order.empty())
        {
            auto item=order.front();order.pop();
            if(holds_alternative<int>(item))
            {
                int num=get<int>(item);
                result.push(num);
            }    
            else
            {
                char op=get<char>(item);
                int d1=result.top();result.pop();
                int d2=result.top();result.pop();
                switch(op)
                {
                    case '+':
                    {
                        result.push(d1+d2);
                        break;
                    }
                    case '-':
                    {
                        result.push(d2-d1);
                        break;                       
                    }
                    case '*':
                    {
                        result.push(d1*d2);
                        break;
                    }
                    case '/':
                    {
                        result.push(d2/d1);
                        break;
                    }
                }
            }            
        }
        cout<<result.top()<<'\n';result.pop();
    }
    return 0;
}