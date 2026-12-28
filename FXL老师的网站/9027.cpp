#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

struct State
{
    long long selected=0;
    long long skipped=0;
};

void add_edge(int a,int b,vector<vector<int>>& relation)
{
    relation[a].push_back(b);
    relation[b].push_back(a);
}

State dp(int n,const vector<long long>& reward,const vector<vector<int>>& relation)
{
    if(n==0)
        return {};

    vector<int> parent(n+1),order{1};
    vector<State> result(n+1);
    for(int i=0;i<n;i++)
    {
        int u=order[i];
        result[u].selected=reward[u];
        for(int v:relation[u])
        {
            if(v==parent[u])
                continue;
            parent[v]=u;
            order.push_back(v);
        }
    }

    // 父节点总是先加入 order，逆序合并时每棵子树的两个状态都已算完。
    for(int i=n-1;i>0;i--)
    {
        int u=order[i],p=parent[u];
        result[p].selected+=result[u].skipped;
        result[p].skipped+=max(result[u].selected,result[u].skipped);
    }
    return result[1];
}

int main()
{
    int T;cin>>T;
    for(int i=0;i<T;i++)
    {
        int n;cin>>n;
        vector<long long> reward(n+1);
        vector<vector<int>> relation(n+1);
        for(int j=1;j<=n;j++)
            cin>>reward[j];
        for(int j=0;j<n-1;j++)
        {
            int a,b;cin>>a>>b;
            add_edge(a,b,relation);
        }
        State result=dp(n,reward,relation);
        cout<<max(result.selected,result.skipped)<<'\n';
    }
    return 0;
}
