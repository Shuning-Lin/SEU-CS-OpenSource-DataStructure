#include<iostream>
#include<vector>
#include<map>
using namespace std;

class node
{
public:
    node(int i,int v):id(i),value(v)
    {
        //empty body
    }

    int id;
    int value;
    vector<int> relation;
    
};

void add_edge(int a,int b,map<int,node*>& Map)
{
    Map[a]->relation.push_back(b);
    Map[b]->relation.push_back(a);
};

int recursion(vector<bool> flag,int n,const map<int,node*>& Map)
{
    if(n==0)
        return 0;

    int result1=0,result2=0;
    vector<bool> flag1=flag,flag2=flag;
    if(flag.at(n))
    {
        flag1[n]=false;
        for(int i:Map.at(n)->relation)
            flag1.at(i)=false;
        result1=Map.at(n)->value+recursion(flag1,n-1,Map);
    }
    flag2[n]=false;
    result2=recursion(flag2,n-1,Map);
    return max(result1,result2);
};

int main()
{
    int T;cin>>T;
    for(int i=0;i<T;i++)
    {
        int n;cin>>n;
        vector<int> reward(n);
        map<int,node*> Map;
        for(int j=1;j<=n;j++)
        {
            int temp;cin>>temp;
            Map[j]=new node(j,temp);
        }
        for(int j=0;j<n-1;j++)
        {
            int a,b;cin>>a>>b;
            add_edge(a,b,Map);
        }
        vector<bool> flag(n+1,true); 
        cout<<recursion(flag,n,Map)<<'\n';
    }
    return 0;
}